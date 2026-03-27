package com.accor.designsystem.carousel

import android.os.Bundle
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.SaverScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.core.os.bundleOf
import java.util.Collections

internal data class PageContentInfos(
    val index0: Int = -1,
    val index1: Int = -1,
    val index2: Int = -1,
) {

    fun getIndex(index: Int) = when (index) {
        0 -> index0
        1 -> index1
        2 -> index2
        else -> -1
    }
}

internal enum class InfiniteCarouselPageState {
    IDLE,
    LEFT_PREFETCH,
    LEFT_SWAP,
    RIGHT_PREFETCH,
    RIGHT_SWAP
}

internal class InfiniteCarouselPageStateHelper(
    private val totalSize: Int,
    private val isRtl: Boolean = false,
    startingIndex: Int = 0,
    private val onPageSelected: (pageIndex: Int) -> Unit,
) {

    // Use more descriptive names and immutable collections where possible
    private var pageIndexes: IntArray = initializePageIndexes()
    private var prefetchPageIndexes: IntArray = pageIndexes.copyOf()
    private var pageState = InfiniteCarouselPageState.IDLE
    private var currentPageIndex = 0
    private var lastSelectedIndex = currentPageIndex
    private val safeStartingIndex: Int
    var pageContentInfos by mutableStateOf(computePageContentInfos())
        private set

    init {
        require(startingIndex >= 0) { "Starting index must be non-negative" }
        safeStartingIndex = if (startingIndex in 0..<totalSize) {
            startingIndex
        } else {
            0
        }
        // Calculate initial currentPageIndex based on startingIndex
        currentPageIndex = calculateInitialCurrentPageIndex()
        pageContentInfos = computePageContentInfos()
    }

    // Extract initialization logic for better readability
    private fun initializePageIndexes(): IntArray {
        var indexes = IntArray(totalSize) { it }

        if (isRtl && totalSize > 0) {
            indexes = indexes.reversedArray()
            if (totalSize > 2) {
                // Cleaner rotation logic
                val rotatedList = indexes.toMutableList()
                Collections.rotate(rotatedList, 1)
                indexes = rotatedList.toIntArray()
            }
        }
        return indexes
    }

    /**
     * Calculates the initial currentPageIndex based on the desired startingIndex
     * This finds the position in pageIndexes array where the startingIndex value is located
     */
    private fun calculateInitialCurrentPageIndex(): Int {
        if (pageIndexes.isEmpty()) return 0
        // Find the position of startingIndex in the pageIndexes array
        val position = pageIndexes.indexOf(safeStartingIndex)
        return if (position != -1) position else 0
    }

    fun endAll() {
        resetToIdleState()
        notifyPageSelected()
    }

    private fun resetToIdleState() {
        pageState = InfiniteCarouselPageState.IDLE
        prefetchPageIndexes = pageIndexes.copyOf()
        updatePageContentInfos()
    }

    fun saveToBundle(): Bundle = bundleOf(
        PAGE_INDEXES_KEY to pageIndexes,
        CURRENT_PAGE_INDEX_KEY to currentPageIndex,
        LAST_SELECTED_INDEX_KEY to lastSelectedIndex,
        STARTING_INDEX_KEY to safeStartingIndex,
        TOTAL_SIZE_KEY to totalSize,
        IS_RTL_KEY to isRtl
    )

    fun leftSwap() {
        if (!canPerformSwap(InfiniteCarouselPageState.LEFT_PREFETCH)) return

        currentPageIndex = normalizeIndex(currentPageIndex + 1)
        prefetchPageIndexes = pageIndexes.copyOf()
        pageState = InfiniteCarouselPageState.LEFT_SWAP
        updatePageContentInfos()
    }

    fun rightSwap() {
        if (!canPerformSwap(InfiniteCarouselPageState.RIGHT_PREFETCH)) return

        currentPageIndex = normalizeIndex(currentPageIndex - 1)
        prefetchPageIndexes = pageIndexes.copyOf()
        pageState = InfiniteCarouselPageState.RIGHT_SWAP
        updatePageContentInfos()
    }

    fun prefetchLeftSwap() {
        if (!canStartPrefetch()) return

        if (shouldPerformPrefetchSwap()) {
            performLeftPrefetchSwap()
        }
        pageState = InfiniteCarouselPageState.LEFT_PREFETCH
        updatePageContentInfos()
    }

    fun prefetchRightSwap() {
        if (!canStartPrefetch()) return

        if (shouldPerformPrefetchSwap()) {
            performRightPrefetchSwap()
        }
        pageState = InfiniteCarouselPageState.RIGHT_PREFETCH
        updatePageContentInfos()
    }

    // Helper methods for better code organization
    private fun canPerformSwap(requiredState: InfiniteCarouselPageState): Boolean {
        return pageState == requiredState && pageIndexes.isNotEmpty()
    }

    private fun canStartPrefetch(): Boolean {
        return pageState == InfiniteCarouselPageState.IDLE
    }

    private fun shouldPerformPrefetchSwap(): Boolean {
        return pageIndexes.size > MAX_DISPLAYABLE_ITEMS
    }

    private fun performLeftPrefetchSwap() {
        val mutableIndexes = pageIndexes.toMutableList()
        val leftPrefetchIndex = normalizeIndex(currentPageIndex + 2)
        val leftIndex = normalizeIndex(currentPageIndex - 1)
        // Swap elements with clearer variable names
        swapElements(mutableIndexes, leftPrefetchIndex, leftIndex)
        prefetchPageIndexes = mutableIndexes.toIntArray()
    }

    private fun performRightPrefetchSwap() {
        val mutableIndexes = pageIndexes.toMutableList()
        val rightPrefetchIndex = normalizeIndex(currentPageIndex - 2)
        val rightIndex = normalizeIndex(currentPageIndex + 1)
        // Swap elements with clearer variable names
        swapElements(mutableIndexes, rightPrefetchIndex, rightIndex)
        prefetchPageIndexes = mutableIndexes.toIntArray()
    }

    private fun swapElements(list: MutableList<Int>, index1: Int, index2: Int) {
        val temp = list[index1]
        list[index1] = list[index2]
        list[index2] = temp
    }

    // Improved index normalization
    private fun normalizeIndex(index: Int): Int {
        if (pageIndexes.isEmpty()) return 0
        return ((index % pageIndexes.size) + pageIndexes.size) % pageIndexes.size
    }

    private fun getPageContentInfosWithIndex(currentIndexOffset: Int): Int {
        if (!isValidOffset(currentIndexOffset)) {
            return INVALID_INDEX
        }
        val activeIndexes = getActivePageIndexes()
        val targetIndex = normalizeIndex(currentPageIndex + currentIndexOffset)

        return if (isValidIndex(targetIndex, activeIndexes)) {
            activeIndexes[targetIndex]
        } else {
            INVALID_INDEX
        }
    }

    private fun isValidOffset(offset: Int): Boolean {
        return when {
            pageIndexes.isEmpty() -> false
            pageIndexes.size == 1 && offset != 0 -> false
            pageIndexes.size == 2 && offset < 0 -> false
            else -> true
        }
    }

    private fun getActivePageIndexes(): IntArray {
        return when (pageState) {
            InfiniteCarouselPageState.LEFT_PREFETCH,
            InfiniteCarouselPageState.RIGHT_PREFETCH,
                -> prefetchPageIndexes

            else -> pageIndexes
        }
    }

    private fun isValidIndex(index: Int, array: IntArray): Boolean {
        return index in array.indices
    }

    private fun computePageContentInfos() = PageContentInfos(
        index0 = getPageContentInfosWithIndex(-1),
        index1 = getPageContentInfosWithIndex(0),
        index2 = getPageContentInfosWithIndex(1),
    )

    private fun updatePageContentInfos() {
        pageContentInfos = computePageContentInfos()
    }

    private fun notifyPageSelected() {
        val selectedPageIndex = getSelectedPageIndex()
        if (selectedPageIndex != INVALID_INDEX && lastSelectedIndex != selectedPageIndex) {
            lastSelectedIndex = selectedPageIndex
            onPageSelected(selectedPageIndex)
        }
    }

    private fun getSelectedPageIndex(): Int {
        val indexPosition = when (pageIndexes.size) {
            1 -> 0
            else -> 1
        }
        return pageContentInfos.getIndex(indexPosition)
    }

    companion object {

        private const val PAGE_INDEXES_KEY = "page_indexes"
        private const val CURRENT_PAGE_INDEX_KEY = "current_page_index"
        private const val MAX_DISPLAYABLE_ITEMS = 3
        private const val INVALID_INDEX = -1
    }
}

private const val TOTAL_SIZE_KEY = "total_size"
private const val IS_RTL_KEY = "is_rtl"
private const val STARTING_INDEX_KEY = "starting_index"
private const val LAST_SELECTED_INDEX_KEY = "last_selected_index"

enum class InfiniteCarouselPositionSaverPolicy {
    /**
     * Use for custom behavior for the starting position of the carousel
     * see https://accor-it.atlassian.net/browse/DAPP-38773
     */
    NONE,

    /**
     * Use to restore the last position
     * When the user navigates back to the carousel, it displays the same state of the carousel when he leaved
     */
    AUTO_SAVE,
}

@Composable
internal fun rememberInfiniteCarouselPageStateHelper(
    size: Int,
    isRtl: Boolean = false,
    startingIndex: Int = 0,
    policy: InfiniteCarouselPositionSaverPolicy = InfiniteCarouselPositionSaverPolicy.NONE,
    onPageSelected: (pageIndex: Int) -> Unit,
) = when (policy) {
    InfiniteCarouselPositionSaverPolicy.NONE -> {
        remember(size, isRtl, startingIndex) {
            mutableStateOf(InfiniteCarouselPageStateHelper(size, isRtl, startingIndex, onPageSelected))
        }
    }

    InfiniteCarouselPositionSaverPolicy.AUTO_SAVE -> {
        rememberSaveable(
            size,
            isRtl,
            stateSaver = object : Saver<InfiniteCarouselPageStateHelper, Bundle> {
                override fun restore(value: Bundle): InfiniteCarouselPageStateHelper {
                    val totalSize = value.getInt(TOTAL_SIZE_KEY, size)
                    val isRtlSaved = value.getBoolean(IS_RTL_KEY, isRtl)
                    val startingIndexSaved = value.getInt(LAST_SELECTED_INDEX_KEY, startingIndex)
                    return InfiniteCarouselPageStateHelper(
                        totalSize = totalSize,
                        isRtl = isRtlSaved,
                        startingIndex = startingIndexSaved,
                        onPageSelected = onPageSelected,
                    )
                }

                override fun SaverScope.save(
                    value: InfiniteCarouselPageStateHelper,
                ) = value.saveToBundle()
            }
        ) {
            mutableStateOf(InfiniteCarouselPageStateHelper(size, isRtl, startingIndex, onPageSelected))
        }
    }
}
