package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.MaskSad: ImageVector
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
                moveTo(155.33f, 186.21f)
                arcToRelative(4f, 4f, 0f, false, true, -5.54f, 1.12f)
                curveTo(142.8f, 182.69f, 137f, 180f, 128f, 180f)
                reflectiveCurveToRelative(-14.8f, 2.69f, -21.79f, 7.33f)
                arcToRelative(4f, 4f, 0f, true, true, -4.42f, -6.66f)
                curveToRelative(7.82f, -5.21f, 15.28f, -8.67f, 26.21f, -8.67f)
                reflectiveCurveToRelative(18.39f, 3.46f, 26.21f, 8.67f)
                arcTo(4f, 4f, 0f, false, true, 155.33f, 186.21f)
                close()
                moveTo(181f, 117.33f)
                curveToRelative(-3.4f, 3.8f, -10.72f, 6.67f, -17f, 6.67f)
                reflectiveCurveToRelative(-13.62f, -2.87f, -17f, -6.67f)
                arcToRelative(4f, 4f, 0f, false, false, -6f, 5.33f)
                curveToRelative(4.92f, 5.5f, 14.37f, 9.34f, 23f, 9.34f)
                reflectiveCurveToRelative(18.06f, -3.84f, 23f, -9.33f)
                arcToRelative(4f, 4f, 0f, true, false, -6f, -5.34f)
                close()
                moveTo(220f, 48f)
                verticalLineToRelative(55.78f)
                curveToRelative(0f, 35f, -9.4f, 68f, -26.48f, 92.92f)
                curveTo(176.13f, 222.05f, 152.86f, 236f, 128f, 236f)
                reflectiveCurveToRelative(-48.13f, -13.95f, -65.52f, -39.29f)
                curveTo(45.4f, 171.83f, 36f, 138.83f, 36f, 103.79f)
                verticalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, true, 16.34f, -11.2f)
                curveTo(66.66f, 42.38f, 95.53f, 51.7f, 128f, 51.7f)
                reflectiveCurveToRelative(61.34f, -9.32f, 75.66f, -14.88f)
                arcTo(12f, 12f, 0f, false, true, 220f, 48f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -5.44f, -3.74f)
                curveTo(191.72f, 50f, 161.77f, 59.7f, 128f, 59.7f)
                reflectiveCurveTo(64.28f, 50f, 49.44f, 44.27f)
                arcTo(4.14f, 4.14f, 0f, false, false, 48f, 44f)
                arcToRelative(3.87f, 3.87f, 0f, false, false, -2.23f, 0.7f)
                arcTo(4f, 4f, 0f, false, false, 44f, 48f)
                verticalLineToRelative(55.77f)
                curveTo(44f, 172.28f, 81.68f, 228f, 128f, 228f)
                reflectiveCurveToRelative(84f, -55.72f, 84f, -124.21f)
                close()
                moveToRelative(-97f, 74.66f)
                arcToRelative(4f, 4f, 0f, true, false, -6f, -5.34f)
                curveToRelative(-3.4f, 3.8f, -10.72f, 6.67f, -17f, 6.67f)
                reflectiveCurveToRelative(-13.62f, -2.87f, -17f, -6.67f)
                arcToRelative(4f, 4f, 0f, false, false, -6f, 5.33f)
                curveToRelative(4.92f, 5.5f, 14.37f, 9.34f, 23f, 9.34f)
                reflectiveCurveTo(110.06f, 128.16f, 115f, 122.67f)
                close()
            }
        }.build()
        return _MaskSad!!
    }

@Suppress("ObjectPropertyName")
private var _MaskSad: ImageVector? = null
