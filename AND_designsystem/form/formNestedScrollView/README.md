# FormNestedScrollView usage

To add it to your layout, add the custom view `FormNestedScrollView`.
It works like a charm only with child which has fixed height.

```xml
 <com.accor.uicomponents.form.formNestedScrollView.FormNestedScrollView
        android:id="@+id/formNestedScrollView"
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        app:absolute_threshold="0.10"
        app:relative_threshold="0.15"
        app:child_fixed_height="true">
        
        <!-- child here -->

</com.accor.uicomponents.form.formNestedScrollView.FormNestedScrollView>
``` 

You can apply those custom attributes through XML (all inherited from TextInputEditText):

```xml
<declare-styleable name="FormNestedScrollView">
    <attr name="relative_threshold" format="float"/>
    <attr name="absolute_threshold" format="float"/>
    <attr name="child_fixed_height" format="boolean"/>
</declare-styleable>
```
- relative_threshold (Float) allows you to define when onThresholdReached if the available scroll height is below the
 screenHeight/2. default value is 0.15F
 - absolute_threshold is used when available scroll height is above  screenHeight/2. In this case the default value 
 is O.10f. 
 
 NB: The available scroll height is define in onDraw. It is the the difference between the NestedScrollView height 
 and its child height.
 
 You can also change those parameters programmatically:

 | name      |     Description    | 
 | ------------- | -------------|
 | formNestedScrollView.relativeThreshold = Float | between 0 and 1f |
 |formNestedScrollView.relativeThreshold = Float | between 0 and 1f | 
 |formNestedScrollView.fixedChildHeight = Boolean | impact the computation of Threshold | 
 
## Public functions

you can call formNestedScrollView.hideKeyboard() to close the keyboard.

## Listener

| name      |     Description    | 
| ------------- | -------------|
| setScrollStateChangeListener(FormNestedScrollView.OnScrollStateChangeListener) | To be notified when the scroll state change  |

```kotlin
  formNestedScrollView.setScrollStateChangeListener(object : FormNestedScrollView.OnScrollStateChangeListener {
            override fun onStateChange(direction: Int, ratio: Double, offset: Float) {
                  //Direction is to define if the scroll is up or down
                  //SCROLL_DIRECTION_DOWN = 0
                  //SCROLL_DIRECTION_UP = 1
           
                 //Ratio is the scroll ratio made during a direction (up or down) 
                 
                 //offset: is ratio of scroll performed on the total available scroll
                Log.d("formNestedScrollView", "$direction $ratio $offset")

            }
            override fun onThresholdReached() {
                 //you can hide keyboard automatically or do whatever you want 
                formNestedScrollView.hideKeyboard()
            }
        })
```