package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowShuffle32: ImageVector
    get() {
        if (_ArrowShuffle32 != null) {
            return _ArrowShuffle32!!
        }
        _ArrowShuffle32 = ImageVector.Builder(
            name = "ArrowShuffle32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25.2f, 5.8f)
                arcToRelative(1f, 1f, 0f, true, false, -1.4f, 1.4f)
                lineTo(25.6f, 9f)
                curveToRelative(-5.18f, 0.17f, -8.35f, 3.34f, -11.22f, 6.21f)
                lineToRelative(-0.09f, 0.08f)
                curveTo(11.26f, 18.33f, 8.53f, 21f, 4f, 21f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                curveToRelative(5.42f, 0f, 8.68f, -3.26f, 11.62f, -6.21f)
                lineToRelative(0.09f, -0.08f)
                curveToRelative(2.93f, -2.94f, 5.58f, -5.54f, 9.87f, -5.7f)
                lineToRelative(-1.79f, 1.78f)
                arcToRelative(1f, 1f, 0f, true, false, 1.42f, 1.42f)
                lineToRelative(3.5f, -3.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.42f)
                lineToRelative(-3.5f, -3.5f)
                close()
                moveTo(4f, 9f)
                curveToRelative(4.4f, 0f, 7.38f, 2.15f, 9.92f, 4.54f)
                lineToRelative(-0.51f, 0.52f)
                lineToRelative(-0.18f, 0.17f)
                lineToRelative(-0.73f, 0.73f)
                curveTo(10.1f, 12.72f, 7.63f, 11f, 4f, 11f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                close()
                moveToRelative(21.6f, 14f)
                curveToRelative(-4.19f, -0.13f, -7.06f, -2.23f, -9.52f, -4.54f)
                lineToRelative(0.51f, -0.51f)
                lineToRelative(0.18f, -0.18f)
                lineToRelative(0.73f, -0.73f)
                curveToRelative(2.3f, 2.16f, 4.67f, 3.82f, 8.08f, 3.95f)
                lineToRelative(-1.79f, -1.78f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, -1.42f)
                lineToRelative(3.5f, 3.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.42f)
                lineToRelative(-3.5f, 3.5f)
                arcToRelative(1f, 1f, 0f, true, true, -1.42f, -1.42f)
                lineToRelative(1.8f, -1.8f)
                close()
            }
        }.build()
        return _ArrowShuffle32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowShuffle32: ImageVector? = null
