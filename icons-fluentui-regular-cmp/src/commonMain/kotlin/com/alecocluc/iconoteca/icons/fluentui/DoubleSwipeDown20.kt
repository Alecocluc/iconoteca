package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DoubleSwipeDown20: ImageVector
    get() {
        if (_DoubleSwipeDown20 != null) {
            return _DoubleSwipeDown20!!
        }
        _DoubleSwipeDown20 = ImageVector.Builder(
            name = "DoubleSwipeDown20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.85f, 17.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineTo(5f, 16.29f)
                verticalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(10.8f)
                lineToRelative(2.15f, -2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineToRelative(-3f, 3f)
                close()
                moveToRelative(9f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineTo(14f, 16.29f)
                verticalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(10.8f)
                lineToRelative(2.15f, -2.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineToRelative(-3f, 3f)
                close()
                moveTo(11f, 5.5f)
                curveToRelative(0f, 1.4f, 0.82f, 2.6f, 2f, 3.16f)
                verticalLineTo(7.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 3f, 0f)
                verticalLineToRelative(1.16f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -5f, -3.16f)
                close()
                moveTo(4f, 8.66f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 3f, 0f)
                verticalLineTo(7.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -3f, 0f)
                verticalLineToRelative(1.16f)
                close()
            }
        }.build()
        return _DoubleSwipeDown20!!
    }

@Suppress("ObjectPropertyName")
private var _DoubleSwipeDown20: ImageVector? = null
