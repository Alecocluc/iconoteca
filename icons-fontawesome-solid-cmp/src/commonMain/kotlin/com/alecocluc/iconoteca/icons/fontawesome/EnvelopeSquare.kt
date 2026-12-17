package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.EnvelopeSquare: ImageVector
    get() {
        if (_EnvelopeSquare != null) {
            return _EnvelopeSquare!!
        }
        _EnvelopeSquare = ImageVector.Builder(
            name = "EnvelopeSquare",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 32f)
                curveTo(28.7f, 32f, 0f, 60.7f, 0f, 96f)
                lineTo(0f, 416f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -320f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 32f)
                close()
                moveTo(209.1f, 267.9f)
                lineTo(108.4f, 207.4f)
                curveToRelative(-7.7f, -4.6f, -12.4f, -12.9f, -12.4f, -21.9f)
                curveToRelative(0f, -14.1f, 11.4f, -25.5f, 25.5f, -25.5f)
                lineToRelative(204.9f, 0f)
                curveToRelative(14.1f, 0f, 25.5f, 11.4f, 25.5f, 25.5f)
                curveToRelative(0f, 9f, -4.7f, 17.3f, -12.4f, 21.9f)
                lineTo(238.9f, 267.9f)
                curveToRelative(-4.5f, 2.7f, -9.6f, 4.1f, -14.9f, 4.1f)
                reflectiveCurveToRelative(-10.4f, -1.4f, -14.9f, -4.1f)
                close()
                moveTo(352f, 237.3f)
                lineToRelative(0f, 82.7f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-192f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -82.7f)
                lineToRelative(96.7f, 58f)
                curveTo(202.1f, 301f, 213f, 304f, 224f, 304f)
                reflectiveCurveToRelative(21.9f, -3f, 31.3f, -8.7f)
                lineToRelative(96.7f, -58f)
                close()
            }
        }.build()
        return _EnvelopeSquare!!
    }

@Suppress("ObjectPropertyName")
private var _EnvelopeSquare: ImageVector? = null
