package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowRotateCounterclockwise24: ImageVector
    get() {
        if (_ArrowRotateCounterclockwise24 != null) {
            return _ArrowRotateCounterclockwise24!!
        }
        _ArrowRotateCounterclockwise24 = ImageVector.Builder(
            name = "ArrowRotateCounterclockwise24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 3f)
                arcToRelative(9f, 9f, 0f, false, false, -4.98f, 16.5f)
                horizontalLineTo(5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, 1.5f)
                horizontalLineToRelative(4.1f)
                curveToRelative(0.38f, 0f, 0.7f, -0.28f, 0.74f, -0.65f)
                lineToRelative(0.01f, -0.1f)
                verticalLineToRelative(-4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, -0.1f)
                verticalLineToRelative(2.49f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 11f, -6.64f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                arcToRelative(9f, 9f, 0f, false, false, -9f, -9f)
                close()
                moveToRelative(0f, 6.25f)
                arcToRelative(2.75f, 2.75f, 0f, true, false, 0f, 5.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 0f, -5.5f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
            }
        }.build()
        return _ArrowRotateCounterclockwise24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRotateCounterclockwise24: ImageVector? = null
