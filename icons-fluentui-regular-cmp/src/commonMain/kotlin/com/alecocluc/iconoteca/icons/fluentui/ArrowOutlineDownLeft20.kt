package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowOutlineDownLeft20: ImageVector
    get() {
        if (_ArrowOutlineDownLeft20 != null) {
            return _ArrowOutlineDownLeft20!!
        }
        _ArrowOutlineDownLeft20 = ImageVector.Builder(
            name = "ArrowOutlineDownLeft20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 16.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.56f, 0.56f)
                lineToRelative(9.7f, -1.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.3f, -0.85f)
                lineToRelative(-1.42f, -1.42f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.71f)
                lineToRelative(4.71f, -4.72f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-4.37f, -4.37f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(7.06f, 7.86f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineTo(4.92f, 6.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.85f, 0.3f)
                lineTo(3f, 16.44f)
                close()
                moveTo(3.67f, 18f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 16.33f)
                lineToRelative(1.08f, -9.7f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.55f, -0.9f)
                lineTo(6.7f, 6.8f)
                lineToRelative(4.36f, -4.36f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, 0f)
                lineToRelative(4.37f, 4.37f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.12f)
                lineToRelative(-4.36f, 4.36f)
                lineToRelative(1.06f, 1.07f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.9f, 2.55f)
                lineTo(3.67f, 18f)
                close()
            }
        }.build()
        return _ArrowOutlineDownLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowOutlineDownLeft20: ImageVector? = null
