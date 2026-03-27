# SafeClick

SafeClickListener is a view extension function which allows you to not trigger the callback of a 
click during an interval (default: 500ms). 

## Usage

To use SafeClick please use the following method:

```kotlin
yourButton.setOnSafeClickListener {
    yourAction()
}
```

You cal also define your own interval in milliseconds:

```kotlin
yourButton.setOnSafeClickListener(1000) {
     yourAction()
}
```

```kotlin
yourButton.setOnSafeClickListener(0) {
     yourAction()
}
```




