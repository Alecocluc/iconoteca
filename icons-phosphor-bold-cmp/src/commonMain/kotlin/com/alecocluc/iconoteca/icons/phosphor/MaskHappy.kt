package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.MaskHappy: ImageVector
    get() {
        if (_MaskHappy != null) {
            return _MaskHappy!!
        }
        _MaskHappy = ImageVector.Builder(
            name = "MaskHappy",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(219.29f, 31.5f)
                arcToRelative(20f, 20f, 0f, false, false, -18.52f, -2.14f)
                curveTo(187f, 34.72f, 159.17f, 43.7f, 128f, 43.7f)
                reflectiveCurveToRelative(-59f, -9f, -72.77f, -14.34f)
                arcTo(20f, 20f, 0f, false, false, 28f, 48f)
                verticalLineToRelative(55.77f)
                curveToRelative(0f, 36.64f, 9.9f, 71.25f, 27.88f, 97.45f)
                curveTo(74.81f, 228.81f, 100.42f, 244f, 128f, 244f)
                reflectiveCurveToRelative(53.19f, -15.19f, 72.12f, -42.76f)
                curveTo(218.1f, 175f, 228f, 140.43f, 228f, 103.79f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 219.29f, 31.5f)
                close()
                moveTo(204f, 103.79f)
                curveToRelative(0f, 31.84f, -8.41f, 61.63f, -23.67f, 83.87f)
                curveTo(166f, 208.51f, 147.43f, 220f, 128f, 220f)
                reflectiveCurveToRelative(-38f, -11.49f, -52.33f, -32.34f)
                curveTo(60.41f, 165.42f, 52f, 135.63f, 52f, 103.79f)
                verticalLineToRelative(-50f)
                curveToRelative(16.59f, 5.95f, 44.67f, 13.94f, 76f, 13.94f)
                reflectiveCurveToRelative(59.41f, -8f, 76f, -13.94f)
                close()
                moveToRelative(-66.11f, 27.37f)
                arcToRelative(12f, 12f, 0f, false, true, 3.61f, -16.58f)
                arcToRelative(41.8f, 41.8f, 0f, false, true, 45f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, -13f, 20.2f)
                arcToRelative(17.81f, 17.81f, 0f, false, false, -19.06f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, -16.59f, -3.61f)
                close()
                moveTo(92f, 132f)
                arcToRelative(19.14f, 19.14f, 0f, false, false, -9.53f, 2.77f)
                arcToRelative(12f, 12f, 0f, true, true, -13f, -20.19f)
                arcToRelative(41.78f, 41.78f, 0f, false, true, 45f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, -13f, 20.19f)
                arcTo(19.21f, 19.21f, 0f, false, false, 92f, 132f)
                close()
                moveToRelative(73.33f, 34.67f)
                arcToRelative(12f, 12f, 0f, false, true, -1.79f, 16.87f)
                arcToRelative(56.92f, 56.92f, 0f, false, true, -71.08f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, 15.08f, -18.67f)
                arcToRelative(32.92f, 32.92f, 0f, false, false, 40.92f, 0f)
                arcTo(12f, 12f, 0f, false, true, 165.33f, 166.67f)
                close()
            }
        }.build()
        return _MaskHappy!!
    }

@Suppress("ObjectPropertyName")
private var _MaskHappy: ImageVector? = null
