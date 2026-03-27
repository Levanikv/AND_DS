# InputNumber usage

![InputNumber](https://github.com/AccorECOM/DesignSystem_AND/blob/develop/uicomponents/src/mock/res/drawable-anydpi/screen_accort_input_number.png)

To add it to your layout, add the custom view called `InputNumberView`  
```xml
<com.accor.uicomponents.inputNumber.InputNumberView
    android:id="@+id/inputNumber"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    app:label="Your label"/>
```

## Custom attributes

You can apply those custom attributes through XML:

```xml
<declare-styleable name="InputNumberView">
    <attr name="label" format="string"/>
</declare-styleable>
```

or through code:

| name      |     Description    | 
| ------------- | -------------|
| inputNumber.label = "2000 pts" | set the label visible between buttons |

## Listener

A listener is available, it is triggered every time you click on + or - button.
 
 ```kotlin
inputNumber.setInputNumberListener(object : InputNumberListener {
    override fun onAddClicked() {
       //Called each time you clicked on + button
    }

    override fun onMaxReached() {
       //Called when user click on - button and the max value is already reached
       //Can be use to provide a dedicated message. Be inspired...
    }
})
 ```
 
 A sample is available in Controls sample activity.
