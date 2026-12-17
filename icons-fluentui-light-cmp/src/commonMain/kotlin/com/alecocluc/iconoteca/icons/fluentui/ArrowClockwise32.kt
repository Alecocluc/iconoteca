package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.ArrowClockwise32: ImageVector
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
                moveTo(4f, 16f)
                arcToRelative(12f, 12f, 0f, false, true, 21.75f, -7f)
                horizontalLineTo(20.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(4.2f)
                arcToRelative(13f, 13f, 0f, true, false, 2.9f, 6.73f)
                arcToRelative(0.48f, 0.48f, 0f, false, false, -0.48f, -0.43f)
                curveToRelative(-0.3f, 0f, -0.54f, 0.28f, -0.5f, 0.58f)
                arcTo(12f, 12f, 0f, true, true, 4f, 16f)
                close()
            }
        }.build()
        return _ArrowClockwise32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowClockwise32: ImageVector? = null
