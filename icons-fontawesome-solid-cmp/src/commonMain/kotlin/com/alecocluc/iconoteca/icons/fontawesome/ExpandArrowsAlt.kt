package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ExpandArrowsAlt: ImageVector
    get() {
        if (_ExpandArrowsAlt != null) {
            return _ExpandArrowsAlt!!
        }
        _ExpandArrowsAlt = ImageVector.Builder(
            name = "ExpandArrowsAlt",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(168f, 32f)
                lineTo(24f, 32f)
                curveTo(10.7f, 32f, 0f, 42.7f, 0f, 56f)
                lineTo(0f, 200f)
                curveToRelative(0f, 9.7f, 5.8f, 18.5f, 14.8f, 22.2f)
                reflectiveCurveTo(34.1f, 223.8f, 41f, 217f)
                lineToRelative(40f, -40f)
                lineToRelative(79f, 79f)
                lineToRelative(-79f, 79f)
                lineToRelative(-40f, -40f)
                curveToRelative(-6.9f, -6.9f, -17.2f, -8.9f, -26.2f, -5.2f)
                reflectiveCurveTo(0f, 302.3f, 0f, 312f)
                lineTo(0f, 456f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                lineToRelative(144f, 0f)
                curveToRelative(9.7f, 0f, 18.5f, -5.8f, 22.2f, -14.8f)
                reflectiveCurveToRelative(1.7f, -19.3f, -5.2f, -26.2f)
                lineToRelative(-40f, -40f)
                lineToRelative(79f, -79f)
                lineToRelative(79f, 79f)
                lineToRelative(-40f, 40f)
                curveToRelative(-6.9f, 6.9f, -8.9f, 17.2f, -5.2f, 26.2f)
                reflectiveCurveTo(270.3f, 480f, 280f, 480f)
                lineToRelative(144f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -144f)
                curveToRelative(0f, -9.7f, -5.8f, -18.5f, -14.8f, -22.2f)
                reflectiveCurveToRelative(-19.3f, -1.7f, -26.2f, 5.2f)
                lineToRelative(-40f, 40f)
                lineToRelative(-79f, -79f)
                lineToRelative(79f, -79f)
                lineToRelative(40f, 40f)
                curveToRelative(6.9f, 6.9f, 17.2f, 8.9f, 26.2f, 5.2f)
                reflectiveCurveTo(448f, 209.7f, 448f, 200f)
                lineToRelative(0f, -144f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                lineTo(280f, 32f)
                curveToRelative(-9.7f, 0f, -18.5f, 5.8f, -22.2f, 14.8f)
                reflectiveCurveTo(256.2f, 66.1f, 263f, 73f)
                lineToRelative(40f, 40f)
                lineToRelative(-79f, 79f)
                lineToRelative(-79f, -79f)
                lineToRelative(40f, -40f)
                curveToRelative(6.9f, -6.9f, 8.9f, -17.2f, 5.2f, -26.2f)
                reflectiveCurveTo(177.7f, 32f, 168f, 32f)
                close()
            }
        }.build()
        return _ExpandArrowsAlt!!
    }

@Suppress("ObjectPropertyName")
private var _ExpandArrowsAlt: ImageVector? = null
