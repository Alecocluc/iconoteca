package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowOutlineDownLeft16: ImageVector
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
                moveTo(9.03f, 1.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, 0f)
                lineToRelative(3.41f, 3.4f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.13f)
                lineTo(10.53f, 11f)
                lineToRelative(1.1f, 1.1f)
                curveToRelative(0.75f, 0.74f, 0.29f, 2.03f, -0.77f, 2.12f)
                lineToRelative(-8.5f, 0.78f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.35f, -1.36f)
                lineToRelative(0.77f, -8.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.13f, -0.77f)
                lineTo(5f, 5.47f)
                lineToRelative(4.02f, -4.03f)
                close()
                moveToRelative(1.41f, 0.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(5.36f, 6.54f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, 0f)
                lineTo(3.2f, 5.08f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.43f, 0.15f)
                lineTo(2f, 13.73f)
                curveToRelative(-0.01f, 0.15f, 0.12f, 0.28f, 0.27f, 0.27f)
                lineToRelative(8.5f, -0.77f)
                curveToRelative(0.21f, -0.02f, 0.3f, -0.28f, 0.16f, -0.43f)
                lineToRelative(-1.46f, -1.45f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(4.38f, -4.39f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-3.4f, -3.41f)
                close()
            }
        }.build()
        return _ArrowOutlineDownLeft16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowOutlineDownLeft16: ImageVector? = null
