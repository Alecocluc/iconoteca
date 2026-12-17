package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowOutlineDownLeft32: ImageVector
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
                moveTo(17.8f, 2.88f)
                arcToRelative(3f, 3f, 0f, false, true, 4.24f, 0f)
                lineToRelative(7.09f, 7.09f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, 4.24f)
                lineToRelative(-6.9f, 6.9f)
                lineToRelative(1.74f, 1.75f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -2.23f, 5.97f)
                lineTo(5.21f, 30f)
                arcToRelative(3f, 3f, 0f, false, true, -3.2f, -3.2f)
                lineToRelative(1.16f, -16.54f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 5.97f, -2.23f)
                lineToRelative(1.75f, 1.75f)
                lineToRelative(6.9f, -6.9f)
                close()
                moveToRelative(2.82f, 1.41f)
                arcToRelative(1f, 1f, 0f, false, false, -1.41f, 0f)
                lineTo(11.6f, 11.9f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 0f)
                lineTo(7.73f, 9.45f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.56f, 0.95f)
                lineTo(4f, 26.93f)
                arcTo(1f, 1f, 0f, false, false, 5.07f, 28f)
                lineToRelative(16.53f, -1.17f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0.96f, -2.55f)
                lineToRelative(-2.46f, -2.46f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.41f)
                lineToRelative(7.61f, -7.61f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.42f)
                lineTo(20.62f, 4.3f)
                close()
            }
        }.build()
        return _ArrowOutlineDownLeft32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowOutlineDownLeft32: ImageVector? = null
