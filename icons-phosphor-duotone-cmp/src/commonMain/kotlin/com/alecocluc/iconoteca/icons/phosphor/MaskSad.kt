package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.MaskSad: ImageVector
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
                moveTo(158.66f, 188.43f)
                arcToRelative(8f, 8f, 0f, false, true, -11.09f, 2.23f)
                curveTo(141.07f, 186.34f, 136f, 184f, 128f, 184f)
                reflectiveCurveToRelative(-13.07f, 2.34f, -19.57f, 6.66f)
                arcToRelative(8f, 8f, 0f, false, true, -8.86f, -13.32f)
                curveTo(108f, 171.73f, 116.06f, 168f, 128f, 168f)
                reflectiveCurveToRelative(20f, 3.73f, 28.43f, 9.34f)
                arcTo(8f, 8f, 0f, false, true, 158.66f, 188.43f)
                close()
                moveTo(189.34f, 114f)
                arcToRelative(8f, 8f, 0f, false, false, -11.3f, 0.62f)
                curveToRelative(-2.68f, 3f, -8.85f, 5.34f, -14f, 5.34f)
                reflectiveCurveToRelative(-11.36f, -2.35f, -14f, -5.34f)
                arcTo(8f, 8f, 0f, false, false, 138f, 125.33f)
                curveToRelative(5.71f, 6.38f, 16.14f, 10.67f, 26f, 10.67f)
                reflectiveCurveToRelative(20.25f, -4.29f, 26f, -10.67f)
                arcTo(8f, 8f, 0f, false, false, 189.34f, 114f)
                close()
                moveTo(224f, 48f)
                verticalLineToRelative(55.77f)
                curveToRelative(0f, 35.84f, -9.65f, 69.65f, -27.18f, 95.18f)
                curveToRelative(-18.16f, 26.46f, -42.6f, 41f, -68.82f, 41f)
                reflectiveCurveToRelative(-50.66f, -14.57f, -68.82f, -41f)
                curveTo(41.65f, 173.44f, 32f, 139.63f, 32f, 103.79f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, true, 53.79f, 33.09f)
                curveTo(67.84f, 38.55f, 96.18f, 47.71f, 128f, 47.71f)
                reflectiveCurveToRelative(60.15f, -9.16f, 74.21f, -14.62f)
                arcTo(16f, 16f, 0f, false, true, 224f, 48f)
                close()
                moveToRelative(-16f, 0f)
                verticalLineToRelative(0f)
                curveToRelative(-15.1f, 5.89f, -45.57f, 15.73f, -80f, 15.73f)
                reflectiveCurveTo(63.1f, 53.87f, 48f, 48f)
                verticalLineToRelative(55.79f)
                curveToRelative(0f, 32.64f, 8.66f, 63.23f, 24.37f, 86.13f)
                curveTo(87.46f, 211.9f, 107.21f, 224f, 128f, 224f)
                reflectiveCurveToRelative(40.54f, -12.1f, 55.63f, -34.08f)
                curveTo(199.34f, 167f, 208f, 136.43f, 208f, 103.79f)
                close()
                moveToRelative(-90f, 77.31f)
                arcTo(8f, 8f, 0f, false, false, 106f, 114.66f)
                curveToRelative(-2.68f, 3f, -8.85f, 5.34f, -14f, 5.34f)
                reflectiveCurveToRelative(-11.36f, -2.35f, -14f, -5.34f)
                arcTo(8f, 8f, 0f, false, false, 66f, 125.33f)
                curveTo(71.75f, 131.71f, 82.18f, 136f, 92f, 136f)
                reflectiveCurveTo(112.25f, 131.71f, 118f, 125.33f)
                close()
            }
        }.build()
        return _MaskSad!!
    }

@Suppress("ObjectPropertyName")
private var _MaskSad: ImageVector? = null
