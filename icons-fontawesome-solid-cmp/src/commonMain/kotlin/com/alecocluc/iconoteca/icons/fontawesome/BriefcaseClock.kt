package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BriefcaseClock: ImageVector
    get() {
        if (_BriefcaseClock != null) {
            return _BriefcaseClock!!
        }
        _BriefcaseClock = ImageVector.Builder(
            name = "BriefcaseClock",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(264f, 48f)
                lineToRelative(112f, 0f)
                curveToRelative(4.4f, 0f, 8f, 3.6f, 8f, 8f)
                lineToRelative(0f, 40f)
                lineToRelative(-128f, 0f)
                lineToRelative(0f, -40f)
                curveToRelative(0f, -4.4f, 3.6f, -8f, 8f, -8f)
                close()
                moveToRelative(-56f, 8f)
                lineToRelative(0f, 40f)
                lineToRelative(-80f, 0f)
                curveToRelative(-35.3f, 0f, -64f, 28.7f, -64f, 64f)
                lineToRelative(0f, 96f)
                lineToRelative(305f, 0f)
                curveToRelative(33.8f, -29.9f, 78.3f, -48f, 127f, -48f)
                curveToRelative(28.6f, 0f, 55.6f, 6.2f, 80f, 17.4f)
                lineToRelative(0f, -65.4f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineToRelative(-80f, 0f)
                lineToRelative(0f, -40f)
                curveToRelative(0f, -30.9f, -25.1f, -56f, -56f, -56f)
                lineTo(264f, 0f)
                curveToRelative(-30.9f, 0f, -56f, 25.1f, -56f, 56f)
                close()
                moveToRelative(80f, 296f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -16f)
                lineToRelative(-192f, 0f)
                lineToRelative(0f, 112f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(193.4f, 0f)
                curveToRelative(-11.2f, -24.4f, -17.4f, -51.4f, -17.4f, -80f)
                curveToRelative(0f, -16.6f, 2.1f, -32.7f, 6f, -48f)
                lineToRelative(-22f, 0f)
                close()
                moveToRelative(352f, 48f)
                arcToRelative(144f, 144f, 0f, true, false, -288f, 0f)
                arcToRelative(144f, 144f, 0f, true, false, 288f, 0f)
                close()
                moveTo(496f, 320f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 48f)
                lineToRelative(32f, 0f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                reflectiveCurveToRelative(-7.2f, 16f, -16f, 16f)
                lineToRelative(-48f, 0f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                close()
            }
        }.build()
        return _BriefcaseClock!!
    }

@Suppress("ObjectPropertyName")
private var _BriefcaseClock: ImageVector? = null
