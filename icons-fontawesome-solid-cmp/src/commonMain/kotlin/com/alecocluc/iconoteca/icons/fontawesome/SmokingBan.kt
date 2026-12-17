package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.SmokingBan: ImageVector
    get() {
        if (_SmokingBan != null) {
            return _SmokingBan!!
        }
        _SmokingBan = ImageVector.Builder(
            name = "SmokingBan",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(99.5f, 144.8f)
                lineToRelative(79.2f, 79.2f)
                lineToRelative(-50.7f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(146.7f, 0f)
                lineToRelative(92.5f, 92.5f)
                curveToRelative(-31.4f, 22.4f, -69.8f, 35.5f, -111.2f, 35.5f)
                curveToRelative(-106f, 0f, -192f, -86f, -192f, -192f)
                curveToRelative(0f, -41.5f, 13.1f, -79.9f, 35.5f, -111.2f)
                close()
                moveTo(333.3f, 288f)
                lineToRelative(-32f, -32f)
                lineToRelative(82.7f, 0f)
                lineToRelative(0f, 32f)
                lineToRelative(-50.7f, 0f)
                close()
                moveToRelative(32f, 32f)
                lineToRelative(18.7f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineTo(269.3f, 224f)
                lineTo(144.8f, 99.5f)
                curveToRelative(31.4f, -22.4f, 69.8f, -35.5f, 111.2f, -35.5f)
                curveToRelative(106f, 0f, 192f, 86f, 192f, 192f)
                curveToRelative(0f, 41.5f, -13.1f, 79.9f, -35.5f, 111.2f)
                lineTo(365.3f, 320f)
                close()
                moveTo(256f, 512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, -512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, 512f)
                close()
                moveTo(272f, 96f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                lineToRelative(32f, 0f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                reflectiveCurveToRelative(7.2f, 16f, 16f, 16f)
                reflectiveCurveToRelative(16f, -7.2f, 16f, -16f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineToRelative(-32f, 0f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                reflectiveCurveToRelative(-7.2f, -16f, -16f, -16f)
                close()
            }
        }.build()
        return _SmokingBan!!
    }

@Suppress("ObjectPropertyName")
private var _SmokingBan: ImageVector? = null
