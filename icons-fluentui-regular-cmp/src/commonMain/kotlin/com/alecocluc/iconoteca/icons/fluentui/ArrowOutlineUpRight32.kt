package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowOutlineUpRight32: ImageVector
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
                moveTo(14.21f, 29.12f)
                arcToRelative(3f, 3f, 0f, false, true, -4.24f, 0f)
                lineToRelative(-7.1f, -7.09f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, -4.24f)
                lineToRelative(6.91f, -6.9f)
                lineToRelative(-1.75f, -1.75f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 2.23f, -5.96f)
                lineTo(26.79f, 2f)
                arcTo(3f, 3f, 0f, false, true, 30f, 5.2f)
                lineToRelative(-1.16f, 16.53f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -5.97f, 2.23f)
                lineToRelative(-1.75f, -1.75f)
                lineToRelative(-6.9f, 6.9f)
                close()
                moveToRelative(-2.83f, -1.41f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 0f)
                lineToRelative(7.6f, -7.61f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 0f)
                lineToRelative(2.46f, 2.46f)
                curveToRelative(0.9f, 0.9f, 2.46f, 0.32f, 2.55f, -0.96f)
                lineTo(28f, 5.07f)
                arcTo(1f, 1f, 0f, false, false, 26.93f, 4f)
                lineTo(10.4f, 5.17f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.95f, 2.56f)
                lineToRelative(2.45f, 2.45f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.42f)
                lineToRelative(-7.6f, 7.6f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.42f)
                lineToRelative(7.08f, 7.09f)
                close()
            }
        }.build()
        return _ArrowOutlineUpRight32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowOutlineUpRight32: ImageVector? = null
