package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.MaskSad: ImageVector
    get() {
        if (_MaskSad != null) {
            return _MaskSad!!
        }
        _MaskSad = ImageVector.Builder(
            name = "MaskSad",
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
                moveToRelative(-66.11f, 9.72f)
                arcToRelative(12f, 12f, 0f, false, true, 16.59f, -3.61f)
                arcToRelative(17.75f, 17.75f, 0f, false, false, 19.06f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, 13f, 20.2f)
                arcToRelative(41.74f, 41.74f, 0f, false, true, -45f, 0f)
                arcTo(12f, 12f, 0f, false, true, 137.89f, 113.51f)
                close()
                moveTo(114.5f, 130.09f)
                arcToRelative(41.72f, 41.72f, 0f, false, true, -45f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, 13f, -20.19f)
                arcToRelative(17.74f, 17.74f, 0f, false, false, 19.07f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, 13f, 20.19f)
                close()
                moveToRelative(43.88f, 57.42f)
                arcToRelative(12f, 12f, 0f, false, true, -16.4f, 4.37f)
                arcToRelative(27.13f, 27.13f, 0f, false, false, -28f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -20.76f)
                arcToRelative(51.14f, 51.14f, 0f, false, true, 52f, 0f)
                arcTo(12f, 12f, 0f, false, true, 158.38f, 187.51f)
                close()
            }
        }.build()
        return _MaskSad!!
    }

@Suppress("ObjectPropertyName")
private var _MaskSad: ImageVector? = null
