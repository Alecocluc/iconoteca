package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DoubleSwipeUp20: ImageVector
    get() {
        if (_DoubleSwipeUp20 != null) {
            return _DoubleSwipeUp20!!
        }
        _DoubleSwipeUp20 = ImageVector.Builder(
            name = "DoubleSwipeUp20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineTo(5f, 3.71f)
                verticalLineTo(14.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(3.7f)
                lineToRelative(2.15f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineToRelative(-3f, -3f)
                close()
                moveToRelative(9f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineTo(14f, 3.71f)
                verticalLineTo(14.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(3.7f)
                lineToRelative(2.15f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-3f, -3f)
                close()
                moveTo(11f, 14.5f)
                curveToRelative(0f, -1.4f, 0.82f, -2.6f, 2f, -3.16f)
                verticalLineToRelative(1.16f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 3f, 0f)
                verticalLineToRelative(-1.16f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -5f, 3.16f)
                close()
                moveToRelative(-7f, -3.16f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 3f, 0f)
                verticalLineToRelative(1.16f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -3f, 0f)
                verticalLineToRelative(-1.16f)
                close()
            }
        }.build()
        return _DoubleSwipeUp20!!
    }

@Suppress("ObjectPropertyName")
private var _DoubleSwipeUp20: ImageVector? = null
