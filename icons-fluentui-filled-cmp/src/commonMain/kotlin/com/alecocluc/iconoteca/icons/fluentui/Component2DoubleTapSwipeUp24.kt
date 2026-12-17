package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Component2DoubleTapSwipeUp24: ImageVector
    get() {
        if (_Component2DoubleTapSwipeUp24 != null) {
            return _Component2DoubleTapSwipeUp24!!
        }
        _Component2DoubleTapSwipeUp24 = ImageVector.Builder(
            name = "Component2DoubleTapSwipeUp24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 8.29f)
                verticalLineToRelative(1.58f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 4.21f, 0.1f)
                lineToRelative(-0.2f, -0.1f)
                verticalLineTo(8.3f)
                arcToRelative(7f, 7f, 0f, true, true, -4.26f, 0.08f)
                lineToRelative(0.25f, -0.08f)
                close()
                moveToRelative(0f, 2.68f)
                verticalLineToRelative(1.8f)
                arcTo(3f, 3f, 0f, false, false, 12f, 18f)
                arcToRelative(3f, 3f, 0f, false, false, 2.14f, -5.1f)
                lineToRelative(-0.14f, -0.14f)
                verticalLineToRelative(-1.8f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -4.2f, 0.1f)
                lineToRelative(0.2f, -0.1f)
                close()
                moveToRelative(1.39f, -8.76f)
                arcToRelative(1f, 1f, 0f, false, true, 1.22f, 0f)
                lineToRelative(0.1f, 0.08f)
                lineToRelative(3f, 3f)
                lineToRelative(0.08f, 0.1f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.22f)
                lineToRelative(-0.08f, 0.1f)
                lineToRelative(-0.1f, 0.08f)
                arcToRelative(1f, 1f, 0f, false, true, -1.22f, 0f)
                lineToRelative(-0.1f, -0.08f)
                lineTo(13f, 5.4f)
                verticalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0.12f)
                verticalLineTo(5.4f)
                lineToRelative(-1.3f, 1.3f)
                lineToRelative(-0.09f, 0.08f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.4f)
                lineToRelative(0.08f, -0.1f)
                lineToRelative(3f, -3f)
                lineToRelative(0.1f, -0.08f)
                close()
            }
        }.build()
        return _Component2DoubleTapSwipeUp24!!
    }

@Suppress("ObjectPropertyName")
private var _Component2DoubleTapSwipeUp24: ImageVector? = null
