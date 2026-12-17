package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Flower: ImageVector
    get() {
        if (_Flower != null) {
            return _Flower!!
        }
        _Flower = ImageVector.Builder(
            name = "Flower",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(215.64f, 128f)
                arcToRelative(44f, 44f, 0f, false, false, -43.82f, -75.9f)
                arcToRelative(44f, 44f, 0f, false, false, -87.64f, 0f)
                arcTo(44f, 44f, 0f, false, false, 40.36f, 128f)
                arcToRelative(44f, 44f, 0f, false, false, 43.82f, 75.89f)
                arcToRelative(44f, 44f, 0f, false, false, 87.64f, 0f)
                arcTo(44f, 44f, 0f, false, false, 215.64f, 128f)
                close()
                moveTo(108f, 128f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, 20f)
                arcTo(20f, 20f, 0f, false, true, 108f, 128f)
                close()
                moveToRelative(72.35f, -53.32f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, 34.64f)
                curveToRelative(-2.65f, 1.53f, -10.52f, 4.88f, -30.1f, 6.42f)
                arcToRelative(44.08f, 44.08f, 0f, false, false, -10.52f, -18.18f)
                curveTo(170.86f, 81.36f, 177.7f, 76.21f, 180.35f, 74.68f)
                close()
                moveTo(128f, 36f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, 20f)
                curveToRelative(0f, 3.06f, -1f, 11.55f, -9.49f, 29.28f)
                arcToRelative(43.79f, 43.79f, 0f, false, false, -21f, 0f)
                curveTo(109f, 67.55f, 108f, 59.06f, 108f, 56f)
                arcTo(20f, 20f, 0f, false, true, 128f, 36f)
                close()
                moveTo(48.33f, 82f)
                arcToRelative(20f, 20f, 0f, false, true, 27.32f, -7.32f)
                curveToRelative(2.65f, 1.53f, 9.49f, 6.68f, 20.62f, 22.88f)
                arcToRelative(44.08f, 44.08f, 0f, false, false, -10.52f, 18.18f)
                curveToRelative(-19.58f, -1.54f, -27.45f, -4.89f, -30.1f, -6.42f)
                arcTo(20f, 20f, 0f, false, true, 48.33f, 82f)
                close()
                moveToRelative(27.32f, 99.32f)
                arcToRelative(20f, 20f, 0f, true, true, -20f, -34.64f)
                curveToRelative(2.65f, -1.53f, 10.52f, -4.88f, 30.1f, -6.42f)
                arcToRelative(44.08f, 44.08f, 0f, false, false, 10.52f, 18.18f)
                curveTo(85.14f, 174.64f, 78.3f, 179.79f, 75.65f, 181.32f)
                close()
                moveTo(128f, 220f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                curveToRelative(0f, -3.06f, 1f, -11.55f, 9.49f, -29.28f)
                arcToRelative(43.79f, 43.79f, 0f, false, false, 21f, 0f)
                curveTo(147f, 188.45f, 148f, 196.94f, 148f, 200f)
                arcTo(20f, 20f, 0f, false, true, 128f, 220f)
                close()
                moveToRelative(79.67f, -46f)
                arcToRelative(20f, 20f, 0f, false, true, -27.32f, 7.32f)
                curveToRelative(-2.65f, -1.53f, -9.49f, -6.68f, -20.62f, -22.88f)
                arcToRelative(44.08f, 44.08f, 0f, false, false, 10.52f, -18.18f)
                curveToRelative(19.58f, 1.54f, 27.45f, 4.89f, 30.1f, 6.42f)
                arcTo(20f, 20f, 0f, false, true, 207.67f, 174f)
                close()
            }
        }.build()
        return _Flower!!
    }

@Suppress("ObjectPropertyName")
private var _Flower: ImageVector? = null
