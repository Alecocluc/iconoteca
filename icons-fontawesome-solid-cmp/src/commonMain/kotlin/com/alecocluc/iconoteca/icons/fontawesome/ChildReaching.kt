package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ChildReaching: ImageVector
    get() {
        if (_ChildReaching != null) {
            return _ChildReaching!!
        }
        _ChildReaching = ImageVector.Builder(
            name = "ChildReaching",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 64f)
                arcToRelative(64f, 64f, 0f, true, false, -128f, 0f)
                arcToRelative(64f, 64f, 0f, true, false, 128f, 0f)
                close()
                moveTo(152.9f, 169.3f)
                curveToRelative(-23.7f, -8.4f, -44.5f, -24.3f, -58.8f, -45.8f)
                lineTo(74.6f, 94.2f)
                curveTo(64.8f, 79.5f, 45f, 75.6f, 30.3f, 85.4f)
                reflectiveCurveTo(11.6f, 115f, 21.4f, 129.8f)
                lineTo(40.9f, 159f)
                curveToRelative(18.1f, 27.1f, 42.8f, 48.4f, 71.1f, 62.4f)
                lineTo(112f, 480f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -96f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -258.4f)
                curveToRelative(29.1f, -14.2f, 54.4f, -36.2f, 72.7f, -64.2f)
                lineToRelative(18.2f, -27.9f)
                curveToRelative(9.6f, -14.8f, 5.4f, -34.6f, -9.4f, -44.3f)
                reflectiveCurveToRelative(-34.6f, -5.5f, -44.3f, 9.4f)
                lineTo(291f, 122.4f)
                curveToRelative(-21.8f, 33.4f, -58.9f, 53.6f, -98.8f, 53.6f)
                curveToRelative(-12.6f, 0f, -24.9f, -2f, -36.6f, -5.8f)
                curveToRelative(-0.9f, -0.3f, -1.8f, -0.7f, -2.7f, -0.9f)
                close()
            }
        }.build()
        return _ChildReaching!!
    }

@Suppress("ObjectPropertyName")
private var _ChildReaching: ImageVector? = null
