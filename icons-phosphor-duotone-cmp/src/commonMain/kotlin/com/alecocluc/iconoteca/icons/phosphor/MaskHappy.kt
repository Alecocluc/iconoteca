package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.MaskHappy: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 48f)
                verticalLineToRelative(55.77f)
                curveTo(216f, 174.6f, 176.6f, 232f, 128f, 232f)
                reflectiveCurveTo(40f, 174.6f, 40f, 103.79f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 10.89f, -7.47f)
                curveTo(66f, 46.41f, 95.11f, 55.71f, 128f, 55.71f)
                reflectiveCurveToRelative(62f, -9.3f, 77.11f, -15.16f)
                arcTo(8f, 8f, 0f, false, true, 216f, 48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(217f, 34.8f)
                arcToRelative(15.94f, 15.94f, 0f, false, false, -14.82f, -1.71f)
                curveTo(188.15f, 38.55f, 159.82f, 47.71f, 128f, 47.71f)
                reflectiveCurveTo(67.84f, 38.55f, 53.79f, 33.09f)
                arcTo(16f, 16f, 0f, false, false, 32f, 48f)
                verticalLineToRelative(55.77f)
                curveToRelative(0f, 35.84f, 9.65f, 69.65f, 27.18f, 95.18f)
                curveToRelative(18.16f, 26.46f, 42.6f, 41f, 68.82f, 41f)
                reflectiveCurveToRelative(50.66f, -14.57f, 68.82f, -41f)
                curveTo(214.35f, 173.44f, 224f, 139.63f, 224f, 103.79f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 217f, 34.8f)
                close()
                moveToRelative(-9f, 69f)
                curveToRelative(0f, 32.64f, -8.66f, 63.23f, -24.37f, 86.13f)
                curveTo(168.54f, 211.9f, 148.79f, 224f, 128f, 224f)
                reflectiveCurveToRelative(-40.54f, -12.1f, -55.63f, -34.08f)
                curveTo(56.66f, 167f, 48f, 136.43f, 48f, 103.79f)
                verticalLineTo(48f)
                curveToRelative(15.11f, 5.87f, 45.58f, 15.71f, 80f, 15.71f)
                reflectiveCurveTo(192.9f, 53.87f, 208f, 48f)
                verticalLineToRelative(55.81f)
                close()
                moveToRelative(-18f, 18.87f)
                arcTo(8f, 8f, 0f, true, true, 178f, 133.33f)
                curveToRelative(-2.68f, -3f, -8.85f, -5.33f, -14f, -5.33f)
                reflectiveCurveToRelative(-11.36f, 2.34f, -14f, 5.33f)
                arcTo(8f, 8f, 0f, true, true, 138f, 122.66f)
                curveToRelative(5.71f, -6.38f, 16.14f, -10.66f, 26f, -10.66f)
                reflectiveCurveTo(184.25f, 116.28f, 190f, 122.66f)
                close()
                moveTo(92f, 128f)
                curveToRelative(-5.19f, 0f, -11.36f, 2.34f, -14f, 5.33f)
                arcTo(8f, 8f, 0f, true, true, 66f, 122.66f)
                curveTo(71.75f, 116.28f, 82.18f, 112f, 92f, 112f)
                reflectiveCurveToRelative(20.25f, 4.28f, 26f, 10.66f)
                arcTo(8f, 8f, 0f, true, true, 106f, 133.33f)
                curveTo(103.36f, 130.34f, 97.19f, 128f, 92f, 128f)
                close()
                moveToRelative(76.45f, 45.19f)
                arcToRelative(52.9f, 52.9f, 0f, false, true, -80.9f, 0f)
                arcTo(8f, 8f, 0f, true, true, 99.72f, 162.8f)
                arcToRelative(36.89f, 36.89f, 0f, false, false, 56.56f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, 12.17f, 10.39f)
                close()
            }
        }.build()
        return _MaskHappy!!
    }

@Suppress("ObjectPropertyName")
private var _MaskHappy: ImageVector? = null
