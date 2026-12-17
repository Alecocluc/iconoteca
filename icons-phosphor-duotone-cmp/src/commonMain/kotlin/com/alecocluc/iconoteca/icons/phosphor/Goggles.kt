package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Goggles: ImageVector
    get() {
        if (_Goggles != null) {
            return _Goggles!!
        }
        _Goggles = ImageVector.Builder(
            name = "Goggles",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 152f)
                curveToRelative(0f, 17.67f, -30.33f, 32f, -48f, 32f)
                arcToRelative(32f, 32f, 0f, false, true, 0f, -64f)
                curveTo(201.67f, 120f, 232f, 134.33f, 232f, 152f)
                close()
                moveTo(72f, 120f)
                curveToRelative(-17.67f, 0f, -48f, 14.33f, -48f, 32f)
                reflectiveCurveToRelative(30.33f, 32f, 48f, 32f)
                arcToRelative(32f, 32f, 0f, false, false, 0f, -64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 136f)
                arcToRelative(72.08f, 72.08f, 0f, false, false, -72f, -72f)
                horizontalLineTo(72f)
                arcTo(72.08f, 72.08f, 0f, false, false, 0f, 136f)
                arcToRelative(24.06f, 24.06f, 0f, false, false, 17f, 23f)
                curveToRelative(6.06f, 20.37f, 37.63f, 33f, 55f, 33f)
                arcToRelative(40.07f, 40.07f, 0f, false, false, 39.2f, -32f)
                horizontalLineToRelative(33.6f)
                arcTo(40.07f, 40.07f, 0f, false, false, 184f, 192f)
                curveToRelative(17.33f, 0f, 48.9f, -12.66f, 55f, -33f)
                arcTo(24.06f, 24.06f, 0f, false, false, 256f, 136f)
                close()
                moveTo(45.45f, 167.74f)
                curveTo(37f, 162.76f, 32f, 156.88f, 32f, 152f)
                reflectiveCurveToRelative(4.91f, -10.61f, 13.13f, -15.55f)
                lineToRelative(37.21f, 37.2f)
                arcTo(23.74f, 23.74f, 0f, false, true, 72f, 176f)
                curveTo(64.47f, 176f, 53.8f, 172.68f, 45.45f, 167.74f)
                close()
                moveToRelative(48.2f, -5.4f)
                lineTo(61f, 129.7f)
                arcTo(42.72f, 42.72f, 0f, false, true, 72f, 128f)
                arcToRelative(24f, 24f, 0f, false, true, 24f, 24f)
                arcTo(23.74f, 23.74f, 0f, false, true, 93.65f, 162.34f)
                close()
                moveTo(160f, 152f)
                arcToRelative(23.88f, 23.88f, 0f, false, true, 5.46f, -15.22f)
                lineTo(201f, 172.32f)
                curveToRelative(-6f, 2.3f, -12.15f, 3.68f, -17f, 3.68f)
                arcTo(24f, 24f, 0f, false, true, 160f, 152f)
                close()
                moveToRelative(55.63f, 12.31f)
                lineToRelative(-35.92f, -35.92f)
                arcTo(24.19f, 24.19f, 0f, false, true, 184f, 128f)
                curveToRelative(7.53f, 0f, 18.2f, 3.32f, 26.55f, 8.26f)
                reflectiveCurveTo(224f, 147.12f, 224f, 152f)
                curveTo(224f, 155.79f, 221f, 160.2f, 215.63f, 164.31f)
                close()
                moveToRelative(22.05f, -22.69f)
                curveTo(229.34f, 123.25f, 200.34f, 112f, 184f, 112f)
                arcToRelative(40.07f, 40.07f, 0f, false, false, -39.2f, 32f)
                horizontalLineTo(111.2f)
                arcTo(40.07f, 40.07f, 0f, false, false, 72f, 112f)
                curveToRelative(-16.34f, 0f, -45.34f, 11.25f, -53.68f, 29.62f)
                arcTo(8f, 8f, 0f, false, true, 16f, 136f)
                arcTo(56.06f, 56.06f, 0f, false, true, 72f, 80f)
                horizontalLineTo(184f)
                arcToRelative(56.06f, 56.06f, 0f, false, true, 56f, 56f)
                arcTo(8f, 8f, 0f, false, true, 237.68f, 141.62f)
                close()
            }
        }.build()
        return _Goggles!!
    }

@Suppress("ObjectPropertyName")
private var _Goggles: ImageVector? = null
