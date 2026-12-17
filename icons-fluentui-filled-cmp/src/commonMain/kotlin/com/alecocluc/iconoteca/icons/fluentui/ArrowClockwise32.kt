package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowClockwise32: ImageVector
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
                moveTo(5.5f, 16f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, 17.3f, -8f)
                horizontalLineToRelative(-2.05f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(1.91f)
                arcToRelative(13f, 13f, 0f, true, false, 4.47f, 9f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0.17f)
                arcTo(10.5f, 10.5f, 0f, true, true, 5.5f, 16f)
                close()
            }
        }.build()
        return _ArrowClockwise32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowClockwise32: ImageVector? = null
