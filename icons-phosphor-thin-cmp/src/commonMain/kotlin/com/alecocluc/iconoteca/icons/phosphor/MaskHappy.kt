package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.MaskHappy: ImageVector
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
                moveTo(187f, 125.33f)
                arcToRelative(4f, 4f, 0f, true, true, -6f, 5.33f)
                curveToRelative(-3.4f, -3.8f, -10.72f, -6.66f, -17f, -6.66f)
                reflectiveCurveToRelative(-13.62f, 2.86f, -17f, 6.66f)
                arcToRelative(4f, 4f, 0f, false, true, -3f, 1.34f)
                arcToRelative(4f, 4f, 0f, false, true, -3f, -6.67f)
                curveToRelative(4.92f, -5.5f, 14.37f, -9.33f, 23f, -9.33f)
                reflectiveCurveTo(182.06f, 119.83f, 187f, 125.33f)
                close()
                moveToRelative(-78f, 5.33f)
                arcToRelative(4f, 4f, 0f, true, false, 6f, -5.33f)
                curveToRelative(-4.92f, -5.5f, -14.37f, -9.33f, -23f, -9.33f)
                reflectiveCurveToRelative(-18.06f, 3.83f, -23f, 9.33f)
                arcTo(4f, 4f, 0f, false, false, 72f, 132f)
                arcToRelative(4f, 4f, 0f, false, false, 3f, -1.34f)
                curveToRelative(3.4f, -3.8f, 10.72f, -6.66f, 17f, -6.66f)
                reflectiveCurveTo(105.62f, 126.86f, 109f, 130.66f)
                close()
                moveToRelative(50.3f, 34.74f)
                arcToRelative(40.89f, 40.89f, 0f, false, true, -62.64f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -6.09f, 5.2f)
                arcToRelative(48.92f, 48.92f, 0f, false, false, 74.82f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -6.09f, -5.2f)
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
            }
        }.build()
        return _MaskHappy!!
    }

@Suppress("ObjectPropertyName")
private var _MaskHappy: ImageVector? = null
