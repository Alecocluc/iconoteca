package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Drop: ImageVector
    get() {
        if (_Drop != null) {
            return _Drop!!
        }
        _Drop = ImageVector.Builder(
            name = "Drop",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(171f, 50.38f)
                arcToRelative(250f, 250f, 0f, false, false, -40.73f, -37.66f)
                arcToRelative(4f, 4f, 0f, false, false, -4.58f, 0f)
                arcTo(250f, 250f, 0f, false, false, 85f, 50.38f)
                curveTo(58.17f, 81.21f, 44f, 113.58f, 44f, 144f)
                arcToRelative(84f, 84f, 0f, false, false, 168f, 0f)
                curveTo(212f, 113.58f, 197.83f, 81.21f, 171f, 50.38f)
                close()
                moveTo(128f, 220f)
                arcToRelative(76.08f, 76.08f, 0f, false, true, -76f, -76f)
                curveToRelative(0f, -35.9f, 21.15f, -67.8f, 38.9f, -88.24f)
                arcTo(255f, 255f, 0f, false, true, 128f, 21f)
                arcToRelative(255f, 255f, 0f, false, true, 37.1f, 34.8f)
                curveTo(182.85f, 76.2f, 204f, 108.1f, 204f, 144f)
                arcTo(76.08f, 76.08f, 0f, false, true, 128f, 220f)
                close()
                moveToRelative(51.94f, -67.33f)
                arcToRelative(53.51f, 53.51f, 0f, false, true, -43.28f, 43.27f)
                arcToRelative(3.68f, 3.68f, 0f, false, true, -0.66f, 0.06f)
                arcToRelative(4f, 4f, 0f, false, true, -0.66f, -7.94f)
                curveToRelative(18.18f, -3.06f, 33.63f, -18.51f, 36.72f, -36.73f)
                arcToRelative(4f, 4f, 0f, false, true, 7.88f, 1.34f)
                close()
            }
        }.build()
        return _Drop!!
    }

@Suppress("ObjectPropertyName")
private var _Drop: ImageVector? = null
