package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Sink: ImageVector
    get() {
        if (_Sink != null) {
            return _Sink!!
        }
        _Sink = ImageVector.Builder(
            name = "Sink",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(288f, 96f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                curveToRelative(0f, -53f, -43f, -96f, -96f, -96f)
                reflectiveCurveToRelative(-96f, 43f, -96f, 96f)
                lineToRelative(0f, 192f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -40f)
                curveToRelative(0f, -30.9f, -25.1f, -56f, -56f, -56f)
                lineToRelative(-48f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(48f, 0f)
                curveToRelative(4.4f, 0f, 8f, 3.6f, 8f, 8f)
                lineToRelative(0f, 40f)
                lineToRelative(-80f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 53f, 43f, 96f, 96f, 96f)
                lineToRelative(256f, 0f)
                curveToRelative(53f, 0f, 96f, -43f, 96f, -96f)
                lineToRelative(0f, -64f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-80f, 0f)
                lineToRelative(0f, -40f)
                curveToRelative(0f, -4.4f, 3.6f, -8f, 8f, -8f)
                lineToRelative(56f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-56f, 0f)
                curveToRelative(-30.9f, 0f, -56f, 25.1f, -56f, 56f)
                lineToRelative(0f, 40f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -192f)
                close()
            }
        }.build()
        return _Sink!!
    }

@Suppress("ObjectPropertyName")
private var _Sink: ImageVector? = null
