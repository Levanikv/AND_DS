# AccorSnackbar usage

AccorSnackbar is like a regular `Snackbar`, but it gives you more flexibility about style and unlike regular 
Snackbar, it's fully compliant with Material Guidelines (In its way).

![AccorSnackbar](https://github.com/AccorECOM/DesignSystem_AND/blob/develop/uicomponents/src/mock/res/drawable-anydpi/screen_accor_snackbar.png)  

## Show AccorSnackbar

To show an AccorSnackbar, use the same constructor as regular `Snackbar`. But it include two additional parameters:

```kotlin
AccorSnackbar.make(
ParentView,         //Mandatory
Message,            //Mandatory
Duration,           //Mandatory
ShortMaxVisible,    //Not mandatory
Type                //Not mandatory
)
```
- ParentView: Ideally a Coordinator layout but it's not mandatory
- Message: String or StringRes
- Duration: 
    - AccorSnackbar.LENGTH_LONG
    - AccorSnackbar.LENGTH_SHORT 
    - AccorSnackbar.LENGTH_INDEFINITE
- ShortMaxVisible: Allows you to define the maximum characters the action button can have before being moved below the
 Message (default is 20)
- Type (deactivated): Allows you to define the style of appearance of the background. You can use:
    - AccorSnackbar.TYPE_NEUTRAL
    - AccorSnackbar.TYPE_INFORMATIVE 
    - AccorSnackbar.TYPE_SUCCESS 
    - AccorSnackbar.TYPE_WARNING 
    - AccorSnackbar.TYPE_DANGER 
    
## Callback: 
You can add a callback to the AccorSnackbar in order to receive notification when AccorSnackbar is shown or dismissed.
Just add .addCallback(object : AccorSnackbar.Callback() {do stuff...} to AccorSnackbar before showing it.


## Example: 
```kotlin
AccorSnackbar.make(it, "AccorSnackbar with an action button with 20 characters", AccorSnackbar
                .LENGTH_LONG)
                .setAnchorView(R.id.bottomAppBar) // make the AccorSnackbar appears above it
                .setAction("20 characters button", View.OnClickListener {
                    //add a button and a listener to it
                    Toast.makeText(this, "you tapped on Snackbar button", Toast.LENGTH_SHORT).show()
                })
                .addCallback(object : AccorSnackbar.Callback() {
                                override fun onShown(inCustomSnackBar: AccorSnackbar) {
                                    super.onShown(inCustomSnackBar)
                                    Toast.makeText(this@AccorSnackbarActivity, "callback: snackbar is shown", Toast.LENGTH_SHORT).show()
                                }
            
                                override fun onDismissed(inTransientBottomBar: AccorSnackbar, inEvent: Int) {
                                    super.onDismissed(inTransientBottomBar, inEvent)
                                    Toast.makeText(this@AccorSnackbarActivity, "callback: snackbar is shown", Toast.LENGTH_SHORT).show()
                                }
                                
                            })
                .show()
```

![AccorSnackbar](https://github.com/AccorECOM/DesignSystem_AND/blob/develop/uicomponents/src/mock/res/drawable-anydpi/screen_accor_snackbar_example.png)   
