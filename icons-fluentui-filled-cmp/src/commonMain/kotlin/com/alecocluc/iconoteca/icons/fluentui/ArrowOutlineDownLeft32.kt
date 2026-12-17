package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowOutlineDownLeft32: ImageVector
    get() {
        if (_ArrowOutlineDownLeft32 != null) {
            return _ArrowOutlineDownLeft32!!
        }
        _ArrowOutlineDownLeft32 = ImageVector.Builder(
            name = "ArrowOutlineDownLeft32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.04f, 2.88f)
                arcToRelative(3f, 3f, 0f, false, false, -4.25f, 0f)
                lineToRelative(-6.9f, 6.9f)
                lineToRelative(-1.75f, -1.75f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -5.97f, 2.23f)
                lineTo(2.01f, 26.8f)
                arcTo(3f, 3f, 0f, false, false, 5.2f, 30f)
                lineToRelative(16.53f, -1.16f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 2.23f, -5.97f)
                lineToRelative(-1.75f, -1.75f)
                lineToRelative(6.9f, -6.9f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -4.24f)
                lineToRelative(-7.08f, -7.1f)
                close()
            }
        }.build()
        return _ArrowOutlineDownLeft32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowOutlineDownLeft32: ImageVector? = null
