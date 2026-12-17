package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.VenusDouble: ImageVector
    get() {
        if (_VenusDouble != null) {
            return _VenusDouble!!
        }
        _VenusDouble = ImageVector.Builder(
            name = "VenusDouble",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 288f)
                arcToRelative(112f, 112f, 0f, true, false, 0f, -224f)
                arcToRelative(112f, 112f, 0f, true, false, 0f, 224f)
                close()
                moveTo(368f, 176f)
                curveToRelative(0f, 86.3f, -62.1f, 158.1f, -144.1f, 173.1f)
                curveToRelative(0.1f, 1f, 0.1f, 1.9f, 0.1f, 2.9f)
                lineToRelative(0f, 64f)
                lineToRelative(32f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -32f)
                lineToRelative(-32f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -1f, 0f, -1.9f, 0.1f, -2.9f)
                curveToRelative(-82f, -15f, -144.1f, -86.8f, -144.1f, -173.1f)
                curveToRelative(0f, -97.2f, 78.8f, -176f, 176f, -176f)
                reflectiveCurveTo(368f, 78.8f, 368f, 176f)
                close()
                moveTo(357.5f, 327f)
                curveToRelative(14.4f, -15.8f, 26.6f, -33.7f, 36.1f, -53.1f)
                curveToRelative(16.1f, 9f, 34.7f, 14.1f, 54.5f, 14.1f)
                curveToRelative(61.9f, 0f, 112f, -50.1f, 112f, -112f)
                reflectiveCurveTo(509.9f, 64f, 448f, 64f)
                curveToRelative(-19.8f, 0f, -38.3f, 5.1f, -54.5f, 14.1f)
                curveToRelative(-9.5f, -19.4f, -21.6f, -37.3f, -36.1f, -53.1f)
                curveToRelative(26.4f, -15.9f, 57.4f, -25f, 90.5f, -25f)
                curveToRelative(97.2f, 0f, 176f, 78.8f, 176f, 176f)
                curveToRelative(0f, 86.3f, -62.1f, 158.1f, -144.1f, 173.1f)
                curveToRelative(0.1f, 0.9f, 0.1f, 1.9f, 0.1f, 2.9f)
                lineToRelative(0f, 64f)
                lineToRelative(32f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -32f)
                lineToRelative(-32f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -1f, 0f, -1.9f, 0.1f, -2.9f)
                curveToRelative(-21.1f, -3.9f, -40.9f, -11.5f, -58.6f, -22.2f)
                close()
            }
        }.build()
        return _VenusDouble!!
    }

@Suppress("ObjectPropertyName")
private var _VenusDouble: ImageVector? = null
