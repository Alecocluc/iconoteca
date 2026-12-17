package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.MugHot: ImageVector
    get() {
        if (_MugHot != null) {
            return _MugHot!!
        }
        _MugHot = ImageVector.Builder(
            name = "MugHot",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(152f, -16f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                curveToRelative(0f, 38.9f, 23.4f, 59.4f, 39.1f, 73.1f)
                lineToRelative(1.1f, 1f)
                curveToRelative(16.3f, 14.3f, 23.8f, 21.8f, 23.8f, 37.9f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                curveToRelative(0f, -38.9f, -23.4f, -59.4f, -39.1f, -73.1f)
                lineToRelative(-1.1f, -1f)
                curveTo(183.5f, 31.7f, 176f, 24.1f, 176f, 8f)
                curveTo(176f, -5.3f, 165.3f, -16f, 152f, -16f)
                close()
                moveTo(96f, 192f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 192f)
                curveToRelative(0f, 53f, 43f, 96f, 96f, 96f)
                lineToRelative(192f, 0f)
                curveToRelative(41.8f, 0f, 77.4f, -26.7f, 90.5f, -64f)
                lineToRelative(5.5f, 0f)
                curveToRelative(70.7f, 0f, 128f, -57.3f, 128f, -128f)
                reflectiveCurveTo(518.7f, 192f, 448f, 192f)
                lineTo(96f, 192f)
                close()
                moveTo(448f, 384f)
                lineToRelative(0f, -128f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                reflectiveCurveToRelative(-28.7f, 64f, -64f, 64f)
                close()
                moveTo(288f, 8f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveTo(240f, -5.3f, 240f, 8f)
                curveToRelative(0f, 38.9f, 23.4f, 59.4f, 39.1f, 73.1f)
                lineToRelative(1.1f, 1f)
                curveToRelative(16.3f, 14.3f, 23.8f, 21.8f, 23.8f, 37.9f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                curveToRelative(0f, -38.9f, -23.4f, -59.4f, -39.1f, -73.1f)
                lineToRelative(-1.1f, -1f)
                curveTo(295.5f, 31.7f, 288f, 24.1f, 288f, 8f)
                close()
            }
        }.build()
        return _MugHot!!
    }

@Suppress("ObjectPropertyName")
private var _MugHot: ImageVector? = null
