# Header usage

There are different header types:

- [Basic Header](#basic-header)
- [Navigation Header](#navigation-header)
- [Advanced Header](#advanced-header)
- [Action Header](#action-header)
- [Collapsing Header](#collasping-header)

## Basic header

![Basic Header](https://github.com/AccorECOM/DesignSystem_AND/blob/develop/uicomponents/src/mock/res/drawable-anydpi/screen_basic_header.png)

It will simply display a title.
To add it to your layout, add the custom view `BasicHeaderView`

```xml
<androidx.coordinatorlayout.widget.CoordinatorLayout xmlns:android="http://schemas.android.com/apk/res/android"
                                                     android:layout_width="match_parent"
                                                     android:layout_height="match_parent">

        <com.accor.uicomponents.header.BasicHeaderView
            android:id="@+id/someHeader"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"/>

</androidx.coordinatorlayout.widget.CoordinatorLayout>
```

You can apply those custom attributes through XML:

```xml
<declare-styleable name="BasicHeaderView">
        <attr name="title" format="string"/>
        <attr name="subtitle" format="string"/>
        <attr name="inverse" format="Boolean"/>
        <attr name="backgroundColor" format="color"/>
</declare-styleable>
```

- `app:title`: **String**   
Allows to set text value as title
- `app:subtitle`: **String**   
Allows to set text value as subtitle
- `app:inverse`: **Boolean**   
Allows to inverse color (to BgPrimary) for toolbar elements (i.e. navigationIcon, menu...)
- `app:backgroundColor`: **ColorRes**   
Allows to specify bg color

or through code:

| name      |     Description    | 
| ------------- | -------------|
| setTitle(text: String)      |        Apply title to header        |
| setSubtitle(text: String) | Apply subtitle to header |

NB: You can remove subtitle by setting subtitle value to "" (setSubtitle("""))

## Navigation header

![Navigation Header](https://github.com/AccorECOM/DesignSystem_AND/blob/develop/uicomponents/src/mock/res/drawable-anydpi/screen_navigation_header.png)

It will display a title and give access to a navigation action. 
To add it to your layout, add the custom view `NavigationHeaderView`


```xml
<androidx.coordinatorlayout.widget.CoordinatorLayout xmlns:android="http://schemas.android.com/apk/res/android"
                                                     android:layout_width="match_parent"
                                                     android:layout_height="match_parent">

        <com.accor.uicomponents.header.NavigationHeaderView
            android:id="@+id/someHeader"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"/>

</androidx.coordinatorlayout.widget.CoordinatorLayout>
```

You can apply those custom attributes through XML:

```xml
    <declare-styleable name="BasicHeaderView">
        <attr name="title" format="string"/>
        <attr name="subtitle" format="string"/>
        <attr name="inverse" format="boolean"/>
        <attr name="backgroundColor" format="color"/>
    </declare-styleable>
    <declare-styleable name="NavigationHeaderView" parent="BasicHeaderView">
        <attr name="navIcon" format="integer"/>
        <attr name="navColor" format="color"/>
    </declare-styleable>
```

| name|Format|Description|Example|Default|
| ------------- | -------------| -------------| -------------| -------------|
|`app:title`|String|(inherited from BasicHeaderView)<br/>Allows to set text value|"Super title"|empty| 
|`app:subtitle`|String|(inherited from BasicHeaderView)<br/>Allows to set text value|"Super subtitle"|empty|
|`app:inverse`|Boolean|(inherited from BasicHeaderView)<br/>Allows to inverse toolbar elements color|true|false|
|`app:backgroundColor`|ColorRes|(inherited from BasicHeaderView)<br/>Allows to set bg color|R.color.greatColor|BgPrimary|
|`app:navIcon`|DrawableRes|Allows to set a navigation icon|R.drawable.ic_great_icon|android back arrow| 
|`app:navColor`|ColorRes|Allows to set a color to navigation icon|R.color.greatColor|Brand| 

or through code:

| name      |     Description    | 
| ------------- | -------------|
| setNavigationIcon(@DrawableRes navIconRes: Int)      |        Allows to set a navigation icon        |
| setNavigationIcon(navIcon: Drawable)      |        Allows to set a navigation icon        |

### Listeners

| name      |     Description    | 
| ------------- | -------------|
| onNavigationClick(navClickAction: () -> Unit)|Listener when navigation icon is clicked| 

## Advanced header

![Adavanced Header](https://github.com/AccorECOM/DesignSystem_AND/blob/develop/uicomponents/src/mock/res/drawable-anydpi/screen_advanced_header.png)

Same as `BasicHeaderView` but it allows to inflate a menu on the toolbar.
To add it to your layout, add the custom view `AdvancedHeaderView`

```xml
<androidx.coordinatorlayout.widget.CoordinatorLayout xmlns:android="http://schemas.android.com/apk/res/android"
                                                     android:layout_width="match_parent"
                                                     android:layout_height="match_parent">

        <com.accor.uicomponents.header.AdvancedHeaderView
            android:id="@+id/advancedHeader"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"/>

</androidx.coordinatorlayout.widget.CoordinatorLayout>
```

### add a menu

| name | Description |
| ------------- | -------------|
| advancedHeader.setUpHeaderMenu(R.menu.YOUR_MENU)| Inflate a menu on the toolbar |

You can also replace an existing menu by calling this menu again.

### hide a menu

| name | Description |
| ------------- | -------------|
| advancedHeader.hideMenu() | Hide a header menu if existing |

### Menu item click listener

| name      |     Description    | 
| ------------- | -------------|
| AdvancedHeader.setOnHeaderMenuItemClickListener(onHeaderMenuClick: () -> Unit)|Listener when menu item is clicked| 

```kotlin
advancedHeader.setOnHeaderMenuItemClickListener(object :HeaderMenuItemListener {
  override fun onHeaderMenuClick(item: MenuItem?): Boolean {
        //do stuff...
      return false
  }
})
```

## Action header

![Action Header](https://github.com/AccorECOM/DesignSystem_AND/blob/develop/uicomponents/src/mock/res/drawable-anydpi/screen_action_header.png)

Same as `NavigationHeader` but it allows to inflate a menu on the toolbar.
To add it to your layout, add the custom view `ActionHeaderView`

```xml
<androidx.coordinatorlayout.widget.CoordinatorLayout xmlns:android="http://schemas.android.com/apk/res/android"
                                                     android:layout_width="match_parent"
                                                     android:layout_height="match_parent">

        <com.accor.uicomponents.header.ActionHeader
            android:id="@+id/actionHeader"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"/>

</androidx.coordinatorlayout.widget.CoordinatorLayout>
```

### add a menu

See AdvancedHeader doc.

### Menu item click listener

See AdvancedHeader doc.

## Collasping header

![Collapsing Header](https://github.com/AccorECOM/DesignSystem_AND/blob/develop/uicomponents/src/mock/res/drawable-anydpi/screen_collapsing_header.png)

Same as `BasicHeader` but it include a CollapsingToolbarLayout.
To add it to your layout, add the custom view `CollapsingHeaderView`

### Usage

:warning: Collapsing header use `Scrollflag` attributes to provide collapse and expand animations. You must use it only in 
       Coordinator layout to provide such animation. :warning:            

```xml
<androidx.coordinatorlayout.widget.CoordinatorLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent">

    <com.accor.uicomponents.header.CollapsingHeaderView
        android:id="@+id/actionHeader"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"/>

</androidx.coordinatorlayout.widget.CoordinatorLayout>
```
