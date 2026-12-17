package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DoubleTapSwipeUp20: ImageVector
    get() {
        if (_DoubleTapSwipeUp20 != null) {
            return _DoubleTapSwipeUp20!!
        }
        _DoubleTapSwipeUp20 = ImageVector.Builder(
            name = "DoubleTapSwipeUp20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.35f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineTo(9.5f, 3.71f)
                verticalLineToRelative(8.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(3.7f)
                lineToRelative(2.15f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-3f, -3f)
                close()
                moveTo(4.5f, 12.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 4f, -5.3f)
                verticalLineToRelative(1.06f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 3f, 0f)
                verticalLineTo(7.2f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -7f, 5.29f)
                close()
                moveToRelative(2f, 0f)
                curveToRelative(0f, -1.4f, 0.82f, -2.6f, 2f, -3.16f)
                verticalLineToRelative(1.16f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 3f, 0f)
                verticalLineTo(9.34f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -5f, 3.16f)
                close()
            }
        }.build()
        return _DoubleTapSwipeUp20!!
    }

@Suppress("ObjectPropertyName")
private var _DoubleTapSwipeUp20: ImageVector? = null
