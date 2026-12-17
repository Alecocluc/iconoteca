package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FireSimple: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 144f)
                arcToRelative(80f, 80f, 0f, false, true, -160f, 0f)
                curveToRelative(0f, -30.57f, 14.42f, -58.26f, 31f, -80f)
                lineToRelative(33f, 32f)
                lineToRelative(26.27f, -72f)
                curveTo(159.86f, 41.92f, 208f, 88.15f, 208f, 144f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(143.38f, 17.85f)
                arcToRelative(8f, 8f, 0f, false, false, -12.63f, 3.41f)
                lineToRelative(-22f, 60.41f)
                lineTo(84.59f, 58.26f)
                arcToRelative(8f, 8f, 0f, false, false, -11.93f, 0.89f)
                curveTo(51f, 87.53f, 40f, 116.08f, 40f, 144f)
                arcToRelative(88f, 88f, 0f, false, false, 176f, 0f)
                curveTo(216f, 84.55f, 165.21f, 36f, 143.38f, 17.85f)
                close()
                moveTo(128f, 216f)
                arcToRelative(72.08f, 72.08f, 0f, false, true, -72f, -72f)
                curveToRelative(0f, -22f, 8.09f, -44.79f, 24.06f, -67.84f)
                lineToRelative(26.37f, 25.58f)
                arcToRelative(8f, 8f, 0f, false, false, 13.09f, -3f)
                lineToRelative(22.27f, -61.07f)
                curveTo(164.21f, 58.08f, 200f, 97.91f, 200f, 144f)
                arcTo(72.08f, 72.08f, 0f, false, true, 128f, 216f)
                close()
            }
        }.build()
        return _FireSimple!!
    }

@Suppress("ObjectPropertyName")
private var _FireSimple: ImageVector? = null
