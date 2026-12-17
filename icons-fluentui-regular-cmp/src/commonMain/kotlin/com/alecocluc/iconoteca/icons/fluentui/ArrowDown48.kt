package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowDown48: ImageVector
    get() {
        if (_ArrowDown48 != null) {
            return _ArrowDown48!!
        }
        _ArrowDown48 = ImageVector.Builder(
            name = "ArrowDown48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25.25f, 5.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineTo(37.7f)
                lineToRelative(-12.6f, -12.83f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1.8f, 1.76f)
                lineToRelative(14.76f, 15f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.78f, 0f)
                lineToRelative(14.75f, -15f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1.78f, -1.76f)
                lineTo(25.25f, 37.7f)
                verticalLineTo(5.25f)
                close()
            }
        }.build()
        return _ArrowDown48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDown48: ImageVector? = null
