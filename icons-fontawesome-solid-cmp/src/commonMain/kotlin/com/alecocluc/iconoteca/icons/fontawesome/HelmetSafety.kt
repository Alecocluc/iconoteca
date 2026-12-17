package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HelmetSafety: ImageVector
    get() {
        if (_HelmetSafety != null) {
            return _HelmetSafety!!
        }
        _HelmetSafety = ImageVector.Builder(
            name = "HelmetSafety",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(352f, 264f)
                lineToRelative(0f, -200f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineToRelative(-64f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 200f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -185.9f)
                curveTo(90f, 109.8f, 32f, 191.8f, 32f, 288f)
                lineToRelative(0f, 64f)
                lineToRelative(512f, 0f)
                lineToRelative(0f, -64f)
                curveToRelative(-1f, -95.2f, -58.4f, -177.7f, -144f, -209.8f)
                lineTo(400f, 264f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                close()
                moveTo(40f, 400f)
                curveToRelative(-22.1f, 0f, -40f, 17.9f, -40f, 40f)
                reflectiveCurveToRelative(17.9f, 40f, 40f, 40f)
                lineToRelative(496f, 0f)
                curveToRelative(22.1f, 0f, 40f, -17.9f, 40f, -40f)
                reflectiveCurveToRelative(-17.9f, -40f, -40f, -40f)
                lineTo(40f, 400f)
                close()
            }
        }.build()
        return _HelmetSafety!!
    }

@Suppress("ObjectPropertyName")
private var _HelmetSafety: ImageVector? = null
