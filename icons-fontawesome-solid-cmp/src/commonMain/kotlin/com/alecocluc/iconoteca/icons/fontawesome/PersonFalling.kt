package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PersonFalling: ImageVector
    get() {
        if (_PersonFalling != null) {
            return _PersonFalling!!
        }
        _PersonFalling = ImageVector.Builder(
            name = "PersonFalling",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 32f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 5.4f)
                curveToRelative(0f, 45f, -23.6f, 86.6f, -62.1f, 109.8f)
                lineToRelative(-4.6f, 2.8f)
                curveTo(131.4f, 184.7f, 96f, 247.1f, 96f, 314.6f)
                lineTo(96f, 384f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -69.4f)
                curveToRelative(0f, -16.7f, 3.3f, -33f, 9.4f, -48f)
                lineTo(359.2f, 500.2f)
                curveToRelative(11.1f, 13.7f, 31.3f, 15.8f, 45f, 4.7f)
                reflectiveCurveToRelative(15.8f, -31.3f, 4.7f, -45f)
                lineTo(295.2f, 320f)
                lineTo(400f, 320f)
                lineTo(438.4f, 371.2f)
                curveToRelative(10.6f, 14.1f, 30.7f, 17f, 44.8f, 6.4f)
                reflectiveCurveToRelative(17f, -30.7f, 6.4f, -44.8f)
                lineToRelative(-43.2f, -57.6f)
                curveTo(437.3f, 263.1f, 423.1f, 256f, 408f, 256f)
                lineToRelative(-89f, 0f)
                lineToRelative(-62.9f, -75.5f)
                curveToRelative(40.3f, -36f, 63.9f, -87.9f, 63.9f, -143.1f)
                lineToRelative(0f, -5.4f)
                close()
                moveTo(104f, 144f)
                arcToRelative(56f, 56f, 0f, true, false, 0f, -112f)
                arcToRelative(56f, 56f, 0f, true, false, 0f, 112f)
                close()
            }
        }.build()
        return _PersonFalling!!
    }

@Suppress("ObjectPropertyName")
private var _PersonFalling: ImageVector? = null
