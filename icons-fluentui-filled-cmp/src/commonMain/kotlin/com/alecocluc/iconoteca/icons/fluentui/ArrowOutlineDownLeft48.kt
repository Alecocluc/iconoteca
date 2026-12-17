package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowOutlineDownLeft48: ImageVector
    get() {
        if (_ArrowOutlineDownLeft48 != null) {
            return _ArrowOutlineDownLeft48!!
        }
        _ArrowOutlineDownLeft48 = ImageVector.Builder(
            name = "ArrowOutlineDownLeft48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.04f, 38.16f)
                arcToRelative(5.25f, 5.25f, 0f, false, false, 5.82f, 5.8f)
                lineToRelative(23.39f, -2.72f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, 2.51f, -7.22f)
                lineToRelative(-2.75f, -2.75f)
                lineToRelative(9.46f, -9.45f)
                arcToRelative(5.25f, 5.25f, 0f, false, false, 0f, -7.43f)
                lineToRelative(-8.83f, -8.84f)
                arcToRelative(5.25f, 5.25f, 0f, false, false, -7.43f, 0f)
                lineTo(16.74f, 15f)
                lineToRelative(-2.84f, -2.79f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -7.2f, 2.56f)
                lineTo(4.04f, 38.16f)
                close()
            }
        }.build()
        return _ArrowOutlineDownLeft48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowOutlineDownLeft48: ImageVector? = null
