package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.RoadSpikes: ImageVector
    get() {
        if (_RoadSpikes != null) {
            return _RoadSpikes!!
        }
        _RoadSpikes = ImageVector.Builder(
            name = "RoadSpikes",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 116.8f)
                curveToRelative(0f, -15.8f, 20.5f, -22f, 29.3f, -8.9f)
                lineToRelative(98.7f, 148f)
                lineToRelative(0f, -139.2f)
                curveToRelative(0f, -15.8f, 20.5f, -22f, 29.3f, -8.9f)
                lineToRelative(98.7f, 148f)
                lineToRelative(0f, -139.2f)
                curveToRelative(0f, -15.8f, 20.5f, -22f, 29.3f, -8.9f)
                lineToRelative(98.7f, 148f)
                lineToRelative(0f, -139.2f)
                curveToRelative(0f, -15.8f, 20.5f, -22f, 29.3f, -8.9f)
                lineTo(606.8f, 302.2f)
                curveToRelative(14.2f, 21.3f, -1.1f, 49.8f, -26.6f, 49.8f)
                lineTo(64f, 352f)
                lineTo(64f, 116.8f)
                close()
                moveTo(32f, 384f)
                lineToRelative(576f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineTo(32f, 448f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                close()
            }
        }.build()
        return _RoadSpikes!!
    }

@Suppress("ObjectPropertyName")
private var _RoadSpikes: ImageVector? = null
