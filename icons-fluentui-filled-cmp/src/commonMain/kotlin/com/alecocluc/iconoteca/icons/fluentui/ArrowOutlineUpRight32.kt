package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowOutlineUpRight32: ImageVector
    get() {
        if (_ArrowOutlineUpRight32 != null) {
            return _ArrowOutlineUpRight32!!
        }
        _ArrowOutlineUpRight32 = ImageVector.Builder(
            name = "ArrowOutlineUpRight32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.97f, 29.12f)
                arcToRelative(3f, 3f, 0f, false, false, 4.24f, 0f)
                lineToRelative(6.9f, -6.9f)
                lineToRelative(1.75f, 1.75f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 5.97f, -2.23f)
                lineTo(30f, 5.21f)
                arcToRelative(3f, 3f, 0f, false, false, -3.2f, -3.2f)
                lineTo(10.25f, 3.18f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -2.23f, 5.96f)
                lineToRelative(1.75f, 1.75f)
                lineToRelative(-6.9f, 6.9f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, 4.24f)
                lineToRelative(7.09f, 7.1f)
                close()
            }
        }.build()
        return _ArrowOutlineUpRight32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowOutlineUpRight32: ImageVector? = null
