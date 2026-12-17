package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Tooth: ImageVector
    get() {
        if (_Tooth != null) {
            return _Tooth!!
        }
        _Tooth = ImageVector.Builder(
            name = "Tooth",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 79.76f)
                curveToRelative(0.07f, 71.42f, -23.48f, 128.23f, -44f, 142.78f)
                arcToRelative(8f, 8f, 0f, false, true, -12.52f, -6f)
                curveTo(158f, 196.31f, 152f, 160f, 128f, 160f)
                reflectiveCurveToRelative(-30f, 36.31f, -31.51f, 56.53f)
                arcToRelative(8f, 8f, 0f, false, true, -12.52f, 6f)
                curveTo(63.48f, 208f, 39.93f, 151.18f, 40f, 79.76f)
                arcTo(47.94f, 47.94f, 0f, false, true, 88f, 32f)
                horizontalLineToRelative(80f)
                arcTo(47.94f, 47.94f, 0f, false, true, 216f, 79.76f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(171f, 71.42f)
                lineTo(149.54f, 80f)
                lineTo(171f, 88.57f)
                arcTo(8f, 8f, 0f, true, true, 165f, 103.42f)
                lineTo(128f, 88.61f)
                lineTo(91f, 103.42f)
                arcTo(8f, 8f, 0f, true, true, 85f, 88.57f)
                lineTo(106.46f, 80f)
                lineTo(85f, 71.42f)
                arcTo(8f, 8f, 0f, true, true, 91f, 56.57f)
                lineToRelative(37f, 14.81f)
                lineToRelative(37f, -14.81f)
                arcTo(8f, 8f, 0f, true, true, 171f, 71.42f)
                close()
                moveToRelative(53f, 8.33f)
                curveToRelative(0f, 42.72f, -8f, 75.4f, -14.7f, 95.28f)
                curveToRelative(-8.72f, 25.8f, -20.62f, 45.49f, -32.64f, 54f)
                arcToRelative(15.69f, 15.69f, 0f, false, true, -15.95f, 1.41f)
                arcToRelative(16.09f, 16.09f, 0f, false, true, -9.18f, -13.36f)
                curveTo(150.68f, 205.58f, 146.48f, 168f, 128f, 168f)
                reflectiveCurveToRelative(-22.68f, 37.59f, -23.53f, 49.11f)
                arcToRelative(16.09f, 16.09f, 0f, false, true, -16f, 14.9f)
                arcToRelative(15.67f, 15.67f, 0f, false, true, -9.13f, -2.95f)
                curveToRelative(-12f, -8.53f, -23.92f, -28.22f, -32.64f, -54f)
                curveTo(40f, 155.15f, 32f, 122.47f, 32f, 79.75f)
                arcTo(56f, 56f, 0f, false, true, 88f, 24f)
                horizontalLineToRelative(80f)
                arcTo(56f, 56f, 0f, false, true, 224f, 79.75f)
                close()
                moveToRelative(-16f, 0f)
                arcTo(40f, 40f, 0f, false, false, 168f, 40f)
                horizontalLineTo(88f)
                arcTo(40f, 40f, 0f, false, false, 48f, 79.76f)
                curveToRelative(0f, 40.55f, 7.51f, 71.4f, 13.85f, 90.14f)
                curveToRelative(11.05f, 32.66f, 23f, 43.37f, 26.61f, 46f)
                curveTo(91.57f, 174.67f, 105.59f, 152f, 128f, 152f)
                reflectiveCurveToRelative(36.45f, 22.71f, 39.49f, 63.94f)
                horizontalLineToRelative(0f)
                curveToRelative(3.6f, -2.59f, 15.57f, -13.26f, 26.66f, -46f)
                curveTo(200.49f, 151.16f, 208f, 120.31f, 208f, 79.76f)
                close()
            }
        }.build()
        return _Tooth!!
    }

@Suppress("ObjectPropertyName")
private var _Tooth: ImageVector? = null
