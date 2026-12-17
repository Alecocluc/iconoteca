package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowCounterclockwise32: ImageVector
    get() {
        if (_ArrowCounterclockwise32 != null) {
            return _ArrowCounterclockwise32!!
        }
        _ArrowCounterclockwise32 = ImageVector.Builder(
            name = "ArrowCounterclockwise32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26.5f, 16f)
                arcTo(10.5f, 10.5f, 0f, false, false, 9.2f, 8f)
                horizontalLineToRelative(2.05f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-5f)
                curveTo(5.56f, 10.5f, 5f, 9.94f, 5f, 9.25f)
                verticalLineToRelative(-5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                verticalLineToRelative(1.91f)
                arcToRelative(13f, 13f, 0f, true, true, -4.47f, 9f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0.17f)
                arcTo(10.5f, 10.5f, 0f, true, false, 26.5f, 16f)
                close()
            }
        }.build()
        return _ArrowCounterclockwise32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCounterclockwise32: ImageVector? = null
