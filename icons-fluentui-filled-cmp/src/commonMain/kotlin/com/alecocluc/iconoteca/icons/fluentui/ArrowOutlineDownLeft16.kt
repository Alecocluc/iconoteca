package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowOutlineDownLeft16: ImageVector
    get() {
        if (_ArrowOutlineDownLeft16 != null) {
            return _ArrowOutlineDownLeft16!!
        }
        _ArrowOutlineDownLeft16 = ImageVector.Builder(
            name = "ArrowOutlineDownLeft16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.15f, 1.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, 0f)
                lineTo(5f, 5.47f)
                lineToRelative(-1.1f, -1.1f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.12f, 0.77f)
                lineTo(1f, 13.64f)
                curveToRelative(-0.08f, 0.78f, 0.58f, 1.43f, 1.35f, 1.36f)
                lineToRelative(8.5f, -0.78f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0.77f, -2.13f)
                lineToRelative(-1.1f, -1.1f)
                lineToRelative(4.03f, -4.02f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.12f)
                lineToRelative(-3.4f, -3.41f)
                close()
            }
        }.build()
        return _ArrowOutlineDownLeft16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowOutlineDownLeft16: ImageVector? = null
