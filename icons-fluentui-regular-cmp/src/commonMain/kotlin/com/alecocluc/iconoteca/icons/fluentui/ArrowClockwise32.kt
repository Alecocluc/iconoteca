package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowClockwise32: ImageVector
    get() {
        if (_ArrowClockwise32 != null) {
            return _ArrowClockwise32!!
        }
        _ArrowClockwise32 = ImageVector.Builder(
            name = "ArrowClockwise32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 16f)
                arcToRelative(11f, 11f, 0f, false, true, 18.55f, -8f)
                horizontalLineTo(21f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(2.62f)
                arcToRelative(13f, 13f, 0f, true, false, 3.96f, 8.3f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0.16f)
                arcTo(11f, 11f, 0f, true, true, 5f, 16f)
                close()
            }
        }.build()
        return _ArrowClockwise32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowClockwise32: ImageVector? = null
