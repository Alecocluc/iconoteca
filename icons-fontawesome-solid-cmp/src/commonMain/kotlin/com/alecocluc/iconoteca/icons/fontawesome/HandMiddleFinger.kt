package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HandMiddleFinger: ImageVector
    get() {
        if (_HandMiddleFinger != null) {
            return _HandMiddleFinger!!
        }
        _HandMiddleFinger = ImageVector.Builder(
            name = "HandMiddleFinger",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 0f)
                curveToRelative(-22.1f, 0f, -40f, 17.9f, -40f, 40f)
                lineToRelative(0f, 164.2f)
                curveToRelative(-8.5f, -7.6f, -19.7f, -12.2f, -32f, -12.2f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                lineToRelative(0f, 80f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                reflectiveCurveToRelative(-16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -55.7f)
                curveToRelative(-2f, 1.4f, -3.9f, 3f, -5.8f, 4.5f)
                lineTo(55f, 284.8f)
                curveTo(40.4f, 297f, 32f, 315f, 32f, 334f)
                lineTo(32f, 372f)
                curveToRelative(0f, 38f, 16.9f, 74f, 46.1f, 98.3f)
                lineToRelative(5.4f, 4.5f)
                curveToRelative(28.8f, 24f, 65f, 37.1f, 102.4f, 37.1f)
                lineTo(304f, 512f)
                curveToRelative(70.7f, 0f, 128f, -57.3f, 128f, -128f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                curveToRelative(-12.4f, 0f, -23.6f, 4.7f, -32.1f, 12.3f)
                curveToRelative(-1.9f, -24.8f, -22.6f, -44.3f, -47.9f, -44.3f)
                curveToRelative(-12.3f, 0f, -23.5f, 4.6f, -32f, 12.2f)
                lineTo(272f, 40f)
                curveToRelative(0f, -22.1f, -17.9f, -40f, -40f, -40f)
                close()
            }
        }.build()
        return _HandMiddleFinger!!
    }

@Suppress("ObjectPropertyName")
private var _HandMiddleFinger: ImageVector? = null
