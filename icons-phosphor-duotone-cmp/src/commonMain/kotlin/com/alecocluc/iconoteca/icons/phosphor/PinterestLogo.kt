package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.PinterestLogo: ImageVector
    get() {
        if (_PinterestLogo != null) {
            return _PinterestLogo!!
        }
        _PinterestLogo = ImageVector.Builder(
            name = "PinterestLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 112f)
                curveToRelative(0f, 44.18f, -32f, 72f, -64f, 72f)
                reflectiveCurveToRelative(-41.63f, -21.07f, -41.63f, -21.07f)
                horizontalLineToRelative(0f)
                lineTo(120f, 88f)
                lineToRelative(13.14f, -55.83f)
                horizontalLineToRelative(0f)
                arcTo(80f, 80f, 0f, false, true, 208f, 112f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 112f)
                curveToRelative(0f, 22.57f, -7.9f, 43.2f, -22.23f, 58.11f)
                curveTo(180.39f, 184f, 162.25f, 192f, 144f, 192f)
                curveToRelative(-17.88f, 0f, -29.82f, -5.86f, -37.43f, -12f)
                lineTo(95.79f, 225.83f)
                arcTo(8f, 8f, 0f, false, true, 88f, 232f)
                arcToRelative(8.24f, 8.24f, 0f, false, true, -1.84f, -0.21f)
                arcToRelative(8f, 8f, 0f, false, true, -6f, -9.62f)
                lineToRelative(32f, -136f)
                arcToRelative(8f, 8f, 0f, false, true, 15.58f, 3.66f)
                lineToRelative(-16.9f, 71.8f)
                curveTo(114f, 166f, 123.3f, 176f, 144f, 176f)
                curveToRelative(27.53f, 0f, 56f, -23.94f, 56f, -64f)
                arcTo(72f, 72f, 0f, true, false, 65.63f, 148f)
                arcToRelative(8f, 8f, 0f, false, true, -13.85f, 8f)
                arcTo(88f, 88f, 0f, true, true, 216f, 112f)
                close()
            }
        }.build()
        return _PinterestLogo!!
    }

@Suppress("ObjectPropertyName")
private var _PinterestLogo: ImageVector? = null
