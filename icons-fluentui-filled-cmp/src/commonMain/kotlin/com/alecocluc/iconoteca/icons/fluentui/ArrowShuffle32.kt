package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowShuffle32: ImageVector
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
                moveTo(25.13f, 5.62f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 1.76f)
                lineToRelative(1.4f, 1.4f)
                curveToRelative(-4.94f, 0.37f, -7.93f, 3.5f, -10.58f, 6.26f)
                lineToRelative(-0.1f, 0.1f)
                curveToRelative(-2.9f, 3.03f, -5.44f, 5.61f, -9.84f, 5.61f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                curveToRelative(5.53f, 0f, 8.74f, -3.35f, 11.56f, -6.29f)
                lineToRelative(0.1f, -0.1f)
                curveToRelative(2.66f, -2.78f, 5f, -5.17f, 8.77f, -5.56f)
                lineToRelative(-1.31f, 1.32f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 1.76f, 1.76f)
                lineToRelative(3.5f, -3.5f)
                curveToRelative(0.5f, -0.48f, 0.5f, -1.28f, 0f, -1.76f)
                lineToRelative(-3.5f, -3.5f)
                close()
                moveTo(4.25f, 8.75f)
                curveToRelative(4.36f, 0f, 7.27f, 2.07f, 9.69f, 4.39f)
                lineToRelative(-0.75f, 0.77f)
                lineToRelative(-0.18f, 0.19f)
                lineToRelative(-0.81f, 0.84f)
                curveToRelative(-2.22f, -2.13f, -4.52f, -3.69f, -7.95f, -3.69f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                close()
                moveToRelative(20.52f, 14.46f)
                curveToRelative(-3.82f, -0.28f, -6.48f, -2.21f, -8.7f, -4.35f)
                lineToRelative(0.74f, -0.77f)
                lineToRelative(0.18f, -0.19f)
                lineToRelative(0.81f, -0.84f)
                curveToRelative(1.98f, 1.9f, 4.03f, 3.35f, 6.88f, 3.64f)
                lineToRelative(-1.31f, -1.32f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, -1.76f)
                lineToRelative(3.5f, 3.5f)
                curveToRelative(0.5f, 0.48f, 0.5f, 1.28f, 0f, 1.76f)
                lineToRelative(-3.5f, 3.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, -1.76f)
                lineToRelative(1.4f, -1.4f)
                close()
            }
        }.build()
        return _ArrowShuffle32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowShuffle32: ImageVector? = null
