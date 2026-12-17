package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FireSimple: ImageVector
    get() {
        if (_FireSimple != null) {
            return _FireSimple!!
        }
        _FireSimple = ImageVector.Builder(
            name = "FireSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140.82f, 20.92f)
                arcToRelative(4f, 4f, 0f, false, false, -6.31f, 1.71f)
                lineToRelative(-24.15f, 66.2f)
                lineTo(81.81f, 61.13f)
                arcToRelative(4f, 4f, 0f, false, false, -6f, 0.44f)
                curveTo(54.71f, 89.25f, 44f, 117f, 44f, 144f)
                arcToRelative(84f, 84f, 0f, false, false, 168f, 0f)
                curveTo(212f, 86.24f, 162.22f, 38.69f, 140.82f, 20.92f)
                close()
                moveTo(128f, 220f)
                arcToRelative(76.08f, 76.08f, 0f, false, true, -76f, -76f)
                curveToRelative(0f, -24.07f, 9.25f, -48.93f, 27.5f, -74f)
                lineToRelative(29.71f, 28.83f)
                arcToRelative(4f, 4f, 0f, false, false, 6.55f, -1.5f)
                lineToRelative(24.3f, -66.6f)
                curveTo(162.27f, 50.09f, 204f, 93.18f, 204f, 144f)
                arcTo(76.08f, 76.08f, 0f, false, true, 128f, 220f)
                close()
            }
        }.build()
        return _FireSimple!!
    }

@Suppress("ObjectPropertyName")
private var _FireSimple: ImageVector? = null
