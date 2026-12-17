package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HandPointRight: ImageVector
    get() {
        if (_HandPointRight != null) {
            return _HandPointRight!!
        }
        _HandPointRight = ImageVector.Builder(
            name = "HandPointRight",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 96f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-208f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(208f, 0f)
                close()
                moveTo(320f, 288f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-64f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(64f, 0f)
                close()
                moveToRelative(64f, -64f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-48f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(48f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                close()
                moveTo(288f, 384f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-64f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(64f, 0f)
                close()
                moveToRelative(-88f, -96f)
                lineToRelative(0.6f, 0f)
                curveToRelative(-5.4f, 9.4f, -8.6f, 20.3f, -8.6f, 32f)
                curveToRelative(0f, 13.2f, 4f, 25.4f, 10.8f, 35.6f)
                curveToRelative(-24.9f, 8.7f, -42.8f, 32.5f, -42.8f, 60.4f)
                curveToRelative(0f, 11.7f, 3.1f, 22.6f, 8.6f, 32f)
                lineToRelative(-8.6f, 0f)
                curveTo(71.6f, 448f, 0f, 376.4f, 0f, 288f)
                lineToRelative(0f, -61.7f)
                curveToRelative(0f, -42.4f, 16.9f, -83.1f, 46.9f, -113.1f)
                lineToRelative(11.6f, -11.6f)
                curveTo(82.5f, 77.5f, 115.1f, 64f, 149f, 64f)
                lineToRelative(27f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 88f)
                curveToRelative(0f, 22.1f, -17.9f, 40f, -40f, 40f)
                reflectiveCurveToRelative(-40f, -17.9f, -40f, -40f)
                lineToRelative(0f, -56f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                reflectiveCurveToRelative(-16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 56f)
                curveToRelative(0f, 39.8f, 32.2f, 72f, 72f, 72f)
                close()
            }
        }.build()
        return _HandPointRight!!
    }

@Suppress("ObjectPropertyName")
private var _HandPointRight: ImageVector? = null
