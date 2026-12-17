package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.MagnifyingGlassChart: ImageVector
    get() {
        if (_MagnifyingGlassChart != null) {
            return _MagnifyingGlassChart!!
        }
        _MagnifyingGlassChart = ImageVector.Builder(
            name = "MagnifyingGlassChart",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(416f, 208f)
                curveToRelative(0f, 45.9f, -14.9f, 88.3f, -40f, 122.7f)
                lineTo(502.6f, 457.4f)
                curveToRelative(12.5f, 12.5f, 12.5f, 32.8f, 0f, 45.3f)
                reflectiveCurveToRelative(-32.8f, 12.5f, -45.3f, 0f)
                lineTo(330.7f, 376f)
                curveTo(296.3f, 401.1f, 253.9f, 416f, 208f, 416f)
                curveTo(93.1f, 416f, 0f, 322.9f, 0f, 208f)
                reflectiveCurveTo(93.1f, 0f, 208f, 0f)
                reflectiveCurveTo(416f, 93.1f, 416f, 208f)
                close()
                moveToRelative(-312f, 8f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                close()
                moveToRelative(80f, -96f)
                lineToRelative(0f, 160f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -160f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                close()
                moveToRelative(80f, 64f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                close()
            }
        }.build()
        return _MagnifyingGlassChart!!
    }

@Suppress("ObjectPropertyName")
private var _MagnifyingGlassChart: ImageVector? = null
