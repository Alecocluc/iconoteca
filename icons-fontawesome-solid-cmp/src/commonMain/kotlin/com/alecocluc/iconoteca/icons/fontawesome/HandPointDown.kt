package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HandPointDown: ImageVector
    get() {
        if (_HandPointDown != null) {
            return _HandPointDown!!
        }
        _HandPointDown = ImageVector.Builder(
            name = "HandPointDown",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 480f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -208f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, 208f)
                close()
                moveTo(224f, 320f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 64f)
                close()
                moveToRelative(-64f, 64f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                close()
                moveToRelative(160f, -96f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 64f)
                close()
                moveToRelative(-96f, -88f)
                lineToRelative(0f, 0.6f)
                curveToRelative(9.4f, -5.4f, 20.3f, -8.6f, 32f, -8.6f)
                curveToRelative(13.2f, 0f, 25.4f, 4f, 35.6f, 10.8f)
                curveToRelative(8.7f, -24.9f, 32.5f, -42.8f, 60.4f, -42.8f)
                curveToRelative(11.7f, 0f, 22.6f, 3.1f, 32f, 8.6f)
                lineToRelative(0f, -8.6f)
                curveTo(384f, 71.6f, 312.4f, 0f, 224f, 0f)
                lineTo(162.3f, 0f)
                curveTo(119.8f, 0f, 79.1f, 16.9f, 49.1f, 46.9f)
                lineTo(37.5f, 58.5f)
                curveTo(13.5f, 82.5f, 0f, 115.1f, 0f, 149f)
                lineToRelative(0f, 27f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(88f, 0f)
                curveToRelative(22.1f, 0f, 40f, -17.9f, 40f, -40f)
                reflectiveCurveToRelative(-17.9f, -40f, -40f, -40f)
                lineToRelative(-56f, 0f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                reflectiveCurveToRelative(7.2f, -16f, 16f, -16f)
                lineToRelative(56f, 0f)
                curveToRelative(39.8f, 0f, 72f, 32.2f, 72f, 72f)
                close()
            }
        }.build()
        return _HandPointDown!!
    }

@Suppress("ObjectPropertyName")
private var _HandPointDown: ImageVector? = null
