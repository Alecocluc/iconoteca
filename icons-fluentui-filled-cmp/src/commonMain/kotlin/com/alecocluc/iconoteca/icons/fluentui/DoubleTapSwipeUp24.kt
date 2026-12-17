package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DoubleTapSwipeUp24: ImageVector
    get() {
        if (_DoubleTapSwipeUp24 != null) {
            return _DoubleTapSwipeUp24!!
        }
        _DoubleTapSwipeUp24 = ImageVector.Builder(
            name = "DoubleTapSwipeUp24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.7f, 2.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineToRelative(-3f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 1.4f)
                lineTo(11f, 5.42f)
                verticalLineTo(15f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(5.41f)
                lineToRelative(1.3f, 1.3f)
                arcToRelative(1f, 1f, 0f, true, false, 1.4f, -1.42f)
                lineToRelative(-3f, -3f)
                close()
                moveTo(4.5f, 15f)
                arcTo(7.5f, 7.5f, 0f, false, true, 10f, 7.77f)
                verticalLineToRelative(2.1f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 4f, 0f)
                verticalLineToRelative(-2.1f)
                arcTo(7.5f, 7.5f, 0f, true, true, 4.5f, 15f)
                close()
                moveToRelative(3f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 2.5f, -4.03f)
                verticalLineToRelative(2.53f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 4f, 0f)
                verticalLineToRelative(-2.53f)
                arcTo(4.5f, 4.5f, 0f, true, true, 7.5f, 15f)
                close()
            }
        }.build()
        return _DoubleTapSwipeUp24!!
    }

@Suppress("ObjectPropertyName")
private var _DoubleTapSwipeUp24: ImageVector? = null
