package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Ticket: ImageVector
    get() {
        if (_Ticket != null) {
            return _Ticket!!
        }
        _Ticket = ImageVector.Builder(
            name = "Ticket",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 64f)
                curveTo(28.7f, 64f, 0f, 92.7f, 0f, 128f)
                lineToRelative(0f, 64f)
                curveTo(0f, 200.8f, 7.4f, 207.7f, 15.7f, 210.6f)
                curveTo(34.5f, 217.1f, 48f, 235f, 48f, 256f)
                reflectiveCurveToRelative(-13.5f, 38.9f, -32.3f, 45.4f)
                curveTo(7.4f, 304.3f, 0f, 311.2f, 0f, 320f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(448f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -8.8f, -7.4f, -15.7f, -15.7f, -18.6f)
                curveToRelative(-18.8f, -6.5f, -32.3f, -24.4f, -32.3f, -45.4f)
                reflectiveCurveToRelative(13.5f, -38.9f, 32.3f, -45.4f)
                curveToRelative(8.3f, -2.9f, 15.7f, -9.8f, 15.7f, -18.6f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 64f)
                close()
                moveTo(416f, 336f)
                lineToRelative(0f, -160f)
                lineToRelative(-256f, 0f)
                lineToRelative(0f, 160f)
                lineToRelative(256f, 0f)
                close()
                moveTo(112f, 160f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(288f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 192f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-288f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -192f)
                close()
            }
        }.build()
        return _Ticket!!
    }

@Suppress("ObjectPropertyName")
private var _Ticket: ImageVector? = null
