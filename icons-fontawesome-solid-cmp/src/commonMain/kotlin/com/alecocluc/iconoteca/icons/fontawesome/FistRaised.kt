package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FistRaised: ImageVector
    get() {
        if (_FistRaised != null) {
            return _FistRaised!!
        }
        _FistRaised = ImageVector.Builder(
            name = "FistRaised",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 112f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -112f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                close()
                moveTo(32f, 64f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveTo(96f, 46.3f, 96f, 64f)
                lineToRelative(0f, 80f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -80f)
                close()
                moveToRelative(192f, 0f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -96f)
                close()
                moveToRelative(96f, 64f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -64f)
                close()
                moveToRelative(-96f, 88f)
                lineToRelative(0f, -0.6f)
                curveToRelative(9.4f, 5.4f, 20.3f, 8.6f, 32f, 8.6f)
                curveToRelative(13.2f, 0f, 25.4f, -4f, 35.6f, -10.8f)
                curveToRelative(8.7f, 24.9f, 32.5f, 42.8f, 60.4f, 42.8f)
                curveToRelative(11.7f, 0f, 22.6f, -3.1f, 32f, -8.6f)
                lineToRelative(0f, 8.6f)
                curveToRelative(0f, 52.3f, -25.1f, 98.8f, -64f, 128f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-160f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -78.4f)
                curveToRelative(-17.3f, -7.9f, -33.2f, -18.8f, -46.9f, -32.5f)
                lineTo(37.5f, 357.5f)
                curveTo(13.5f, 333.5f, 0f, 300.9f, 0f, 267f)
                lineToRelative(0f, -27f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                lineToRelative(88f, 0f)
                curveToRelative(22.1f, 0f, 40f, 17.9f, 40f, 40f)
                reflectiveCurveToRelative(-17.9f, 40f, -40f, 40f)
                lineToRelative(-56f, 0f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                reflectiveCurveToRelative(7.2f, 16f, 16f, 16f)
                lineToRelative(56f, 0f)
                curveToRelative(39.8f, 0f, 72f, -32.2f, 72f, -72f)
                close()
            }
        }.build()
        return _FistRaised!!
    }

@Suppress("ObjectPropertyName")
private var _FistRaised: ImageVector? = null
