package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowRotateCounterclockwise24: ImageVector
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
                arcToRelative(9f, 9f, 0f, false, false, -4.13f, 17f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -0.12f, 2f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -0.88f)
                verticalLineTo(17f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, -0.12f)
                verticalLineTo(18.33f)
                arcTo(7f, 7f, 0f, true, true, 19f, 12f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(9f, 9f, 0f, false, false, -9f, -9f)
                close()
                moveToRelative(0f, 6f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
            }
        }.build()
        return _ArrowRotateCounterclockwise24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRotateCounterclockwise24: ImageVector? = null
