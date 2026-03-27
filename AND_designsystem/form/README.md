# TextField usage

There are different TextField types:

- [Regular TextField](#regular-textfield)
   - [Mandatory Character Helper](#mandatory-character-helper)
- [DropDown TextField](#dropdown-textfield)
- [ChoiceList TextField](#choicelist-textfield)

## Regular TextField

To add it to your layout, add the custom view `TextFieldView` with some style.

```xml
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
              android:layout_width="match_parent"
              android:layout_height="match_parent"
              android:orientation="vertical">

        <com.accor.uicomponents.form.TextFieldView
            style="@style/DesignSystem.Theme.TextField.Outlined"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:hint="Regular"/>

</LinearLayout>
```

NB: It's compulsory to precise a style from Design System. Default one is `DesignSystem.Theme.TextField.Outlined`  

You can apply those custom attributes through XML (all inherited from TextInputEditText):

```xml
    <declare-styleable name="TextFieldView">
        <attr name="android:inputType"/>
        <attr name="android:text"/>
        <attr name="android:maxLength"/>
        <attr name="android:enabled"/>
    </declare-styleable>
```

or some of them through code:

| name      |     Description    | 
| ------------- | -------------|
| setInputType(type: Int)     |        Apply inputType to field |
|setText(text: String)| Set text into field|

### State

You can enable or disable a textfield trough XML:
```xml
<com.accor.uicomponents.form.TextFieldView
    ...                                       
    android:enabled="false/>
```

or through code:

| name      |     Description    | 
| ------------- | -------------|
| isEnabled = true/false   |       Apply a state to field |


### Listeners

| name      |     Description    | 
| ------------- | -------------|
| setTextEventsListener(textEventsListener: TextEventsListener)    |       To be notified when event occurs on TextField |

```kotlin
interface TextEventsListener {
    fun onTextChanged(text: String) {}
}
```

### Pre-configured styles:

#### Regular: `DesignSystem.Theme.TextField.Outlined`
![Regular TextField](https://github.com/AccorECOM/DesignSystem_AND/blob/develop/uicomponents/src/mock/res/drawable-anydpi/screen_regular_textfield.png)
#### With clearable text: `DesignSystem.Theme.TextField.Outlined.Clearable`  
![Clearable TextField](https://github.com/AccorECOM/DesignSystem_AND/blob/develop/uicomponents/src/mock/res/drawable-anydpi/screen_clearable_textfield.png)  
#### With password toggle: `DesignSystem.Theme.TextField.Outlined.Password`  
![Password TextField](https://github.com/AccorECOM/DesignSystem_AND/blob/develop/uicomponents/src/mock/res/drawable-anydpi/screen_password_textfield.png)    

NB: You can set `useDrawableTinting` to false to avoid tinting drawable if there are not icons but regular images.

## Mandatory Character Helper
![Mandatory Character Group](https://github.com/AccorECOM/DesignSystem_AND/blob/develop/uicomponents/src/mock/res/drawable-anydpi/screen_mandatory_character_group.png)

In association with TextField, you can use MandatoryCharacterGroup view
```xml
<com.accor.uicomponents.form.mandatoryCharacter.MandatoryCharacterGroup
      android:id="@+id/mandatoryCharacterGroup"
      android:paddingStart="@dimen/space_m"
      android:paddingEnd="@dimen/space_m"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"/>
```
Then you can inflate MandatoryCharacterHelper:
```kotlin
mandatoryCharacterGroup.addMandatoryHelper(
        "Password must contains at least 4 characters",
        MandatoryCharacterHelper.STATE_INITIAL
    )
```
MandatoryCharacterHelper has three states which manage icon appearance:
STATE_INITIAL,
STATE_SUCCESS,
STATE_ERROR

To access to MandatoryCharacterHelpers from MandatoryCharacterGroup just call:
```kotlin
mandatoryCharacterGroup.mandatoryHelperList[index]
```

For example change the state:
```kotlin
mandatoryCharacterGroup.mandatoryHelperList[index].state = MandatoryCharacterHelper.STATE_SUCCESS
```

## DropDown TextField

![DropDown TextField](https://github.com/AccorECOM/DesignSystem_AND/blob/develop/uicomponents/src/mock/res/drawable-anydpi/screen_dropdown_textfield.png)  

To add it to your layout, add the custom view `DropDownTextFieldView` with correct style.  

```xml
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
              android:layout_width="match_parent"
              android:layout_height="match_parent"
              android:orientation="vertical">

            <com.accor.uicomponents.form.DropDownTextFieldView
                android:id="@+id/dropDownTextFieldView"
                style="@style/DesignSystem.Theme.TextField.DropDown"
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:hint="Drop Down"
                android:text="Selected value"/>

</LinearLayout>
```

NB: It's compulsory to precise the style from Design System `DesignSystem.Theme.TextField.DropDown`

You can apply those funtions:

| name      |     Description    | 
| ------------- | -------------|
| **DEPRECATED** ~~setContent(content: List<Pair<String, String>>)~~ |  ~~Init field with content~~ |
| setContent(content: List<DropdownItem>) | Init field with content |

DropdownItem has following arguments:

```kotlin
DropdownItem(
    val code: String,                                   // Mandatory
    val value: String,                                  // Mandatory
    @DrawableRes val iconRes: Int? = null,              // Optional
    @ColorRes val iconColorRes: Int? = R.color.IconBrand,// Optional
    val useDrawableTinting: Boolean? = true             // Optional
)
```

E.G.

```kotlin
dropDownTextFieldView.setContent(
                listOf(
                    DropdownItem(
                        code = "IconSimple",
                        value = "Icon",
                        iconRes = R.drawable.ic_android_black_24dp
                    ),
                    DropdownItem(
                        code = "IconTintAccent",
                        value = "You can tint each icon differently of you have to",
                        iconRes = R.drawable.ic_android_black_24dp,
                        iconColorRes = R.color.Accent
                    ),
                    DropdownItem(
                        code = "IconNoTint",
                        value = "You can disable tint too",
                        iconRes = R.drawable.ic_android_black_24dp,
                        useDrawableTinting = false
                    ),
                    DropdownItem(
                        code = "IconScaled",
                        value = "Icons are automatically scaled to be 32dpX32dp",
                        iconRes = R.drawable.mandatory_icon_green
                    ),
                    DropdownItem(
                        code = "IconColored",
                        value = "If you used colored icon, you must disable tint",
                        iconRes = R.drawable.image_mastercard,
                        useDrawableTinting = false
                    ),
                    DropdownItem(
                        code = "NoIcon",
                        value = "If the list of dropdown items contains at least one icon, other items inflate a blank " +
                            "drawable to be aligned"
                    )
            )
        )
```

### Listeners

| name      |     Description    | 
| ------------- | -------------|
| setDropDownEventsListener(dropDownEventsListener: DropDownEventsListener)    |       To be notified when event occurs on DropDownTextField |

```kotlin
interface DropDownEventsListener {
 /**
     * Called when a item has been clicked.
     *
     * @param view The parent view that was clicked
     * @param pair Item clicked
     */
    @Deprecated("Please use onItemClick(View, DropdownItem)")
    fun onItemClick(view: View, pair: Pair<String, String>) {}

    /**
     * Called when a item has been clicked.
     *
     * @param view The parent view that was clicked
     * @param item Item clicked
     */
    fun onItemClick(view: View, item: DropdownItem) {}
}
```


## ChoiceList TextField

![ChoiceList TextField](https://github.com/AccorECOM/DesignSystem_AND/blob/develop/uicomponents/src/mock/res/drawable-anydpi/screen_choicelist_textfield.png)  

To add it to your layout, add the custom view `ChoiceListTextFieldView` with correct style.  

```xml
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
              android:layout_width="match_parent"
              android:layout_height="match_parent"
              android:orientation="vertical">

           <com.accor.uicomponents.form.ChoiceListTextFieldView
                android:id="@+id/choiceListTextFieldView"
                style="@style/DesignSystem.Theme.TextField.Outlined"
                android:layout_width="match_parent"
                android:layout_height="wrap_content"
                android:hint="Choice List"/>

</LinearLayout>
```

### Listeners

| name      |     Description    | 
| ------------- | -------------|
| onClick(clickAction: () -> Unit)    |       To apply a function when ChoiceListTextField is clicked|
| setCustomAccessory(Icon, Color) | To customize the acccessory item|
| hideAccessory() | Ability to hide accessory|
