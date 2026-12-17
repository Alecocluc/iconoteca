package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Crown: ImageVector
    get() {
        if (_Crown != null) {
            return _Crown!!
        }
        _Crown = ImageVector.Builder(
            name = "Crown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(239.78f, 86.62f)
                lineTo(202.78f, 200f)
                reflectiveCurveTo(176f, 184f, 128f, 184f)
                reflectiveCurveToRelative(-74.78f, 16f, -74.78f, 16f)
                lineToRelative(-37f, -113.37f)
                arcToRelative(4.1f, 4.1f, 0f, false, true, 5.72f, -5f)
                lineToRelative(53.41f, 26.62f)
                arcToRelative(4.11f, 4.11f, 0f, false, false, 5.36f, -1.56f)
                lineTo(124.48f, 34f)
                arcToRelative(4.11f, 4.11f, 0f, false, true, 7f, 0f)
                lineToRelative(43.77f, 72.74f)
                arcToRelative(4.12f, 4.12f, 0f, false, false, 5.35f, 1.56f)
                lineToRelative(53.43f, -26.64f)
                arcTo(4.1f, 4.1f, 0f, false, true, 239.78f, 86.62f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(243.84f, 76.19f)
                arcToRelative(12.08f, 12.08f, 0f, false, false, -13.34f, -1.7f)
                lineToRelative(-50.21f, 25f)
                lineTo(138.37f, 29.86f)
                arcToRelative(12.11f, 12.11f, 0f, false, false, -20.74f, 0f)
                lineTo(75.71f, 99.52f)
                lineToRelative(-50.19f, -25f)
                arcTo(12.11f, 12.11f, 0f, false, false, 8.62f, 89.12f)
                lineToRelative(37f, 113.36f)
                arcToRelative(8f, 8f, 0f, false, false, 11.68f, 4.4f)
                curveTo(57.55f, 206.73f, 83.12f, 192f, 128f, 192f)
                reflectiveCurveToRelative(70.45f, 14.73f, 70.68f, 14.87f)
                arcToRelative(8f, 8f, 0f, false, false, 11.71f, -4.39f)
                lineToRelative(37f, -113.33f)
                arcTo(12.06f, 12.06f, 0f, false, false, 243.84f, 76.19f)
                close()
                moveTo(198f, 188.83f)
                curveTo(186f, 183.74f, 162.08f, 176f, 128f, 176f)
                reflectiveCurveToRelative(-58f, 7.74f, -70f, 12.83f)
                lineTo(26.71f, 93f)
                lineToRelative(45.07f, 22.47f)
                arcToRelative(12.17f, 12.17f, 0f, false, false, 15.78f, -4.59f)
                lineTo(128f, 43.66f)
                lineToRelative(40.44f, 67.2f)
                arcToRelative(12.18f, 12.18f, 0f, false, false, 15.77f, 4.59f)
                lineTo(229.29f, 93f)
                close()
                moveToRelative(-22.13f, -32f)
                arcToRelative(8f, 8f, 0f, false, true, -7.87f, 6.61f)
                arcToRelative(8.36f, 8.36f, 0f, false, true, -1.4f, -0.12f)
                arcToRelative(228.2f, 228.2f, 0f, false, false, -77.22f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -2.78f, -15.76f)
                arcToRelative(244.42f, 244.42f, 0f, false, true, 82.78f, 0f)
                arcTo(8f, 8f, 0f, false, true, 175.88f, 156.8f)
                close()
            }
        }.build()
        return _Crown!!
    }

@Suppress("ObjectPropertyName")
private var _Crown: ImageVector? = null
