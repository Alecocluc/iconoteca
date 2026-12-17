package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PersonThroughWindow: ImageVector
    get() {
        if (_PersonThroughWindow != null) {
            return _PersonThroughWindow!!
        }
        _PersonThroughWindow = ImageVector.Builder(
            name = "PersonThroughWindow",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 64f)
                lineToRelative(224f, 0f)
                lineToRelative(0f, 9.8f)
                curveToRelative(0f, 39f, -23.7f, 74f, -59.9f, 88.4f)
                curveToRelative(-60.5f, 24.2f, -100.1f, 82.7f, -100.1f, 147.9f)
                lineToRelative(0f, 73.8f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -320f)
                close()
                moveToRelative(288f, 0f)
                lineToRelative(224f, 0f)
                lineToRelative(0f, 320f)
                lineToRelative(-67.7f, 0f)
                lineToRelative(-3.7f, -4.5f)
                lineToRelative(-75.2f, -90.2f)
                curveToRelative(-9.1f, -10.9f, -22.6f, -17.3f, -36.9f, -17.3f)
                lineToRelative(-71.1f, 0f)
                lineToRelative(-41f, -63.1f)
                curveToRelative(-0.3f, -0.5f, -0.6f, -1f, -1f, -1.4f)
                curveToRelative(44.7f, -29f, 72.5f, -79f, 72.5f, -133.6f)
                lineToRelative(0f, -9.8f)
                close()
                moveToRelative(73f, 320f)
                lineToRelative(-26.6f, 0f)
                lineToRelative(42.7f, 64f)
                lineToRelative(150.9f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                lineToRelative(0f, -352f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineTo(48f, 0f)
                curveTo(21.5f, 0f, 0f, 21.5f, 0f, 48f)
                lineTo(0f, 400f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                lineToRelative(260.2f, 0f)
                lineToRelative(33.2f, 49.8f)
                curveToRelative(9.8f, 14.7f, 29.7f, 18.7f, 44.4f, 8.9f)
                reflectiveCurveToRelative(18.7f, -29.7f, 8.9f, -44.4f)
                lineToRelative(-84.2f, -126.2f)
                lineToRelative(74.6f, 0f)
                lineToRelative(40f, 48f)
                close()
                moveToRelative(-159.5f, 0f)
                lineToRelative(-73.5f, 0f)
                lineToRelative(0f, -73.8f)
                curveToRelative(0f, -10.2f, 1.6f, -20.1f, 4.7f, -29.5f)
                lineTo(265.5f, 384f)
                close()
                moveTo(192f, 128f)
                arcToRelative(48f, 48f, 0f, true, false, -96f, 0f)
                arcToRelative(48f, 48f, 0f, true, false, 96f, 0f)
                close()
            }
        }.build()
        return _PersonThroughWindow!!
    }

@Suppress("ObjectPropertyName")
private var _PersonThroughWindow: ImageVector? = null
