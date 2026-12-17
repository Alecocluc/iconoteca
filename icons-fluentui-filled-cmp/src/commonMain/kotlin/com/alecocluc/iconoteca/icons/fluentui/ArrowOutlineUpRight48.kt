package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowOutlineUpRight48: ImageVector
    get() {
        if (_ArrowOutlineUpRight48 != null) {
            return _ArrowOutlineUpRight48!!
        }
        _ArrowOutlineUpRight48 = ImageVector.Builder(
            name = "ArrowOutlineUpRight48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(43.97f, 9.85f)
                arcToRelative(5.25f, 5.25f, 0f, false, false, -5.82f, -5.8f)
                lineTo(14.76f, 6.75f)
                arcTo(4.25f, 4.25f, 0f, false, false, 12.24f, 14f)
                lineTo(15f, 16.74f)
                lineToRelative(-9.45f, 9.45f)
                arcToRelative(5.25f, 5.25f, 0f, false, false, 0f, 7.42f)
                lineToRelative(8.83f, 8.85f)
                arcToRelative(5.25f, 5.25f, 0f, false, false, 7.43f, 0f)
                lineTo(31.26f, 33f)
                lineToRelative(2.85f, 2.8f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, 7.2f, -2.56f)
                lineToRelative(2.66f, -23.39f)
                close()
            }
        }.build()
        return _ArrowOutlineUpRight48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowOutlineUpRight48: ImageVector? = null
