package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.LinuxLogo: ImageVector
    get() {
        if (_LinuxLogo != null) {
            return _LinuxLogo!!
        }
        _LinuxLogo = ImageVector.Builder(
            name = "LinuxLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 216f)
                horizontalLineTo(168f)
                curveToRelative(-8f, -14.35f, -22.91f, -24f, -40f, -24f)
                reflectiveCurveToRelative(-32f, 9.65f, -40f, 24f)
                horizontalLineTo(32f)
                reflectiveCurveTo(64f, 176f, 64f, 96f)
                arcToRelative(64f, 64f, 0f, false, true, 128f, 0f)
                curveTo(192f, 176f, 224f, 216f, 224f, 216f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(229f, 222.25f)
                arcTo(8f, 8f, 0f, false, true, 217.76f, 221f)
                curveTo(216.39f, 219.27f, 184f, 177.86f, 184f, 96f)
                arcTo(56f, 56f, 0f, false, false, 72f, 96f)
                curveToRelative(0f, 81.86f, -32.37f, 123.27f, -33.75f, 125f)
                arcToRelative(8f, 8f, 0f, false, true, -12.51f, -10f)
                curveToRelative(0.15f, -0.2f, 7.69f, -9.9f, 15.13f, -28.74f)
                curveTo(47.77f, 164.8f, 56f, 135.64f, 56f, 96f)
                arcToRelative(72f, 72f, 0f, false, true, 144f, 0f)
                curveToRelative(0f, 39.64f, 8.23f, 68.8f, 15.13f, 86.28f)
                curveToRelative(7.48f, 18.94f, 15.06f, 28.64f, 15.14f, 28.74f)
                arcTo(8f, 8f, 0f, false, true, 229f, 222.25f)
                close()
                moveTo(100f, 96f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 100f, 96f)
                close()
                moveToRelative(68f, 12f)
                arcToRelative(12f, 12f, 0f, true, false, -12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 168f, 108f)
                close()
                moveTo(99.58f, 136.84f)
                arcToRelative(8f, 8f, 0f, false, false, -7.15f, 14.31f)
                lineToRelative(32f, 16f)
                arcToRelative(7.94f, 7.94f, 0f, false, false, 7.15f, 0f)
                lineToRelative(32f, -16f)
                arcToRelative(8f, 8f, 0f, false, false, -7.16f, -14.31f)
                lineTo(128f, 151.05f)
                close()
                moveTo(128f, 184f)
                arcToRelative(54.07f, 54.07f, 0f, false, false, -47f, 28.11f)
                arcToRelative(8f, 8f, 0f, true, false, 14f, 7.78f)
                arcToRelative(37.35f, 37.35f, 0f, false, true, 66f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, 14f, -7.78f)
                arcTo(54.07f, 54.07f, 0f, false, false, 128f, 184f)
                close()
            }
        }.build()
        return _LinuxLogo!!
    }

@Suppress("ObjectPropertyName")
private var _LinuxLogo: ImageVector? = null
