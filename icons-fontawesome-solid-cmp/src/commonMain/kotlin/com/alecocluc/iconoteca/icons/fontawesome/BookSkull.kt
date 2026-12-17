package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BookSkull: ImageVector
    get() {
        if (_BookSkull != null) {
            return _BookSkull!!
        }
        _BookSkull = ImageVector.Builder(
            name = "BookSkull",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 512f)
                lineToRelative(320f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(0f, -66.7f)
                curveToRelative(18.6f, -6.6f, 32f, -24.4f, 32f, -45.3f)
                lineToRelative(0f, -288f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineTo(96f, 0f)
                curveTo(43f, 0f, 0f, 43f, 0f, 96f)
                lineTo(0f, 416f)
                curveToRelative(0f, 53f, 43f, 96f, 96f, 96f)
                close()
                moveTo(64f, 416f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(256f, 0f)
                lineToRelative(0f, 64f)
                lineToRelative(-256f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                close()
                moveTo(272f, 163.2f)
                lineToRelative(0f, 12.8f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                lineToRelative(-64f, 0f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -12.8f)
                curveToRelative(-19.4f, -11.7f, -32f, -30.3f, -32f, -51.2f)
                curveToRelative(0f, -35.3f, 35.8f, -64f, 80f, -64f)
                reflectiveCurveToRelative(80f, 28.7f, 80f, 64f)
                curveToRelative(0f, 20.9f, -12.6f, 39.5f, -32f, 51.2f)
                close()
                moveTo(208f, 112f)
                arcToRelative(16f, 16f, 0f, true, false, -32f, 0f)
                arcToRelative(16f, 16f, 0f, true, false, 32f, 0f)
                close()
                moveToRelative(48f, 16f)
                arcToRelative(16f, 16f, 0f, true, false, 0f, -32f)
                arcToRelative(16f, 16f, 0f, true, false, 0f, 32f)
                close()
                moveToRelative(74.2f, 95.7f)
                curveToRelative(4.6f, 10.1f, 0.1f, 21.9f, -9.9f, 26.5f)
                lineToRelative(-47.9f, 21.8f)
                lineToRelative(47.9f, 21.8f)
                curveToRelative(10.1f, 4.6f, 14.5f, 16.4f, 9.9f, 26.5f)
                reflectiveCurveToRelative(-16.4f, 14.5f, -26.5f, 9.9f)
                lineTo(224f, 294f)
                lineTo(144.3f, 330.2f)
                curveToRelative(-10.1f, 4.6f, -21.9f, 0.1f, -26.5f, -9.9f)
                reflectiveCurveToRelative(-0.1f, -21.9f, 9.9f, -26.5f)
                lineToRelative(47.9f, -21.8f)
                lineToRelative(-47.9f, -21.8f)
                curveToRelative(-10.1f, -4.6f, -14.5f, -16.4f, -9.9f, -26.5f)
                reflectiveCurveToRelative(16.4f, -14.5f, 26.5f, -9.9f)
                lineTo(224f, 250f)
                lineTo(303.7f, 213.8f)
                curveToRelative(10.1f, -4.6f, 21.9f, -0.1f, 26.5f, 9.9f)
                close()
            }
        }.build()
        return _BookSkull!!
    }

@Suppress("ObjectPropertyName")
private var _BookSkull: ImageVector? = null
