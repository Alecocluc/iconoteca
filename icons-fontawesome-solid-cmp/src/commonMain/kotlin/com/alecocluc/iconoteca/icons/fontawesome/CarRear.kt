package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CarRear: ImageVector
    get() {
        if (_CarRear != null) {
            return _CarRear!!
        }
        _CarRear = ImageVector.Builder(
            name = "CarRear",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(165.4f, 96f)
                lineToRelative(181.2f, 0f)
                curveToRelative(13.6f, 0f, 25.7f, 8.6f, 30.2f, 21.4f)
                lineToRelative(26.1f, 74.6f)
                lineToRelative(-293.8f, 0f)
                lineToRelative(26.1f, -74.6f)
                curveToRelative(4.5f, -12.8f, 16.6f, -21.4f, 30.2f, -21.4f)
                close()
                moveToRelative(-90.6f, 0.3f)
                lineTo(39.6f, 196.8f)
                curveTo(16.4f, 206.4f, 0f, 229.3f, 0f, 256f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 23.7f, 12.9f, 44.4f, 32f, 55.4f)
                lineTo(32f, 448f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(32f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -32f)
                lineToRelative(256f, 0f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(32f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -40.6f)
                curveToRelative(19.1f, -11.1f, 32f, -31.7f, 32f, -55.4f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -26.7f, -16.4f, -49.6f, -39.6f, -59.2f)
                lineTo(437.2f, 96.3f)
                curveTo(423.7f, 57.8f, 387.4f, 32f, 346.6f, 32f)
                lineTo(165.4f, 32f)
                curveToRelative(-40.8f, 0f, -77.1f, 25.8f, -90.6f, 64.3f)
                close()
                moveTo(208f, 288f)
                lineToRelative(96f, 0f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                lineToRelative(-96f, 0f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                close()
                moveTo(48f, 280f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                lineToRelative(32f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-32f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                close()
                moveToRelative(360f, -24f)
                lineToRelative(32f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-32f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                close()
            }
        }.build()
        return _CarRear!!
    }

@Suppress("ObjectPropertyName")
private var _CarRear: ImageVector? = null
