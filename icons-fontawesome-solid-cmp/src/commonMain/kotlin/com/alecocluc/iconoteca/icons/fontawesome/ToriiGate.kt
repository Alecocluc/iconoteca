package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ToriiGate: ImageVector
    get() {
        if (_ToriiGate != null) {
            return _ToriiGate!!
        }
        _ToriiGate = ImageVector.Builder(
            name = "ToriiGate",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 96f)
                lineTo(0f, 28.5f)
                curveTo(0f, 21.6f, 5.6f, 16f, 12.5f, 16f)
                curveTo(14.8f, 16f, 17f, 16.6f, 19f, 17.8f)
                lineTo(58f, 41.2f)
                curveTo(82.9f, 56.1f, 111.3f, 64f, 140.3f, 64f)
                lineToRelative(167.4f, 0f)
                curveToRelative(29f, 0f, 57.5f, -7.9f, 82.3f, -22.8f)
                lineToRelative(39f, -23.4f)
                curveToRelative(1.9f, -1.2f, 4.2f, -1.8f, 6.4f, -1.8f)
                curveToRelative(6.9f, 0f, 12.5f, 5.6f, 12.5f, 12.5f)
                lineTo(448f, 96f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineToRelative(0f, 64f)
                lineToRelative(16f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-16f, 0f)
                lineToRelative(0f, 192f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -192f)
                lineToRelative(-192f, 0f)
                lineToRelative(0f, 192f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -192f)
                lineToRelative(-16f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(16f, 0f)
                lineToRelative(0f, -64f)
                curveTo(28.7f, 160f, 0f, 131.3f, 0f, 96f)
                close()
                moveTo(128f, 224f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, 64f)
                close()
                moveToRelative(128f, 0f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, 64f)
                close()
            }
        }.build()
        return _ToriiGate!!
    }

@Suppress("ObjectPropertyName")
private var _ToriiGate: ImageVector? = null
