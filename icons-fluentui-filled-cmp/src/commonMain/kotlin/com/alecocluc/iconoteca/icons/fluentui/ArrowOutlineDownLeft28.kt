package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowOutlineDownLeft28: ImageVector
    get() {
        if (_ArrowOutlineDownLeft28 != null) {
            return _ArrowOutlineDownLeft28!!
        }
        _ArrowOutlineDownLeft28 = ImageVector.Builder(
            name = "ArrowOutlineDownLeft28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.54f, 2.66f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -3.18f, 0f)
                lineToRelative(-6.6f, 6.6f)
                lineToRelative(-1.6f, -1.6f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -3.83f, 1.39f)
                lineTo(2f, 23.55f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 2.44f, 2.44f)
                lineToRelative(14.5f, -1.32f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 1.4f, -3.83f)
                lineToRelative(-1.61f, -1.6f)
                lineToRelative(6.6f, -6.6f)
                curveToRelative(0.88f, -0.88f, 0.88f, -2.3f, 0f, -3.18f)
                lineToRelative(-6.8f, -6.8f)
                close()
            }
        }.build()
        return _ArrowOutlineDownLeft28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowOutlineDownLeft28: ImageVector? = null
