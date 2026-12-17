package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Grains: ImageVector
    get() {
        if (_Grains != null) {
            return _Grains!!
        }
        _Grains = ImageVector.Builder(
            name = "Grains",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 60f)
                arcToRelative(83.5f, 83.5f, 0f, false, false, -33.88f, 7.16f)
                curveToRelative(-13f, -30.78f, -43f, -46.08f, -44.33f, -46.74f)
                arcToRelative(4f, 4f, 0f, false, false, -3.58f, 0f)
                curveToRelative(-1.32f, 0.66f, -31.3f, 16f, -44.33f, 46.74f)
                arcTo(83.5f, 83.5f, 0f, false, false, 48f, 60f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(80f)
                arcToRelative(84f, 84f, 0f, false, false, 168f, 0f)
                verticalLineTo(64f)
                arcTo(4f, 4f, 0f, false, false, 208f, 60f)
                close()
                moveTo(124f, 219.9f)
                arcTo(76.11f, 76.11f, 0f, false, true, 52f, 144f)
                verticalLineTo(124.1f)
                arcTo(76.11f, 76.11f, 0f, false, true, 124f, 200f)
                close()
                moveToRelative(0f, -55.63f)
                arcTo(84.12f, 84.12f, 0f, false, false, 52f, 116.1f)
                verticalLineToRelative(-48f)
                arcTo(76.11f, 76.11f, 0f, false, true, 124f, 144f)
                close()
                moveTo(89.05f, 70.75f)
                curveToRelative(10.07f, -24.22f, 32.46f, -38.47f, 39f, -42.19f)
                curveToRelative(6.49f, 3.72f, 28.88f, 18f, 38.95f, 42.19f)
                arcTo(84.43f, 84.43f, 0f, false, false, 128f, 118.41f)
                arcTo(84.43f, 84.43f, 0f, false, false, 89.05f, 70.75f)
                close()
                moveTo(204f, 144f)
                arcToRelative(76.11f, 76.11f, 0f, false, true, -72f, 75.9f)
                verticalLineTo(200f)
                arcToRelative(76.11f, 76.11f, 0f, false, true, 72f, -75.9f)
                close()
                moveToRelative(0f, -27.9f)
                arcToRelative(84.12f, 84.12f, 0f, false, false, -72f, 48.17f)
                verticalLineTo(144f)
                arcToRelative(76.11f, 76.11f, 0f, false, true, 72f, -75.9f)
                close()
            }
        }.build()
        return _Grains!!
    }

@Suppress("ObjectPropertyName")
private var _Grains: ImageVector? = null
