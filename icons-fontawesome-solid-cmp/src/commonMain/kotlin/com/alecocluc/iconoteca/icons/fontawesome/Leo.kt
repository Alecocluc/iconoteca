package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Leo: ImageVector
    get() {
        if (_Leo != null) {
            return _Leo!!
        }
        _Leo = ImageVector.Builder(
            name = "Leo",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 0f)
                curveToRelative(72.9f, 0f, 132f, 59.1f, 132f, 132f)
                lineToRelative(0f, 5.4f)
                lineToRelative(-0.1f, 1.4f)
                lineToRelative(-23.8f, 270f)
                curveToRelative(0.4f, 21.7f, 18.2f, 39.2f, 40f, 39.2f)
                curveToRelative(22.1f, 0f, 40f, -17.9f, 40f, -40f)
                lineToRelative(0f, -40f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 40f)
                curveToRelative(0f, 57.4f, -46.6f, 104f, -104f, 104f)
                reflectiveCurveTo(304f, 465.4f, 304f, 408f)
                lineToRelative(0f, -1.4f)
                lineToRelative(0.1f, -1.4f)
                lineToRelative(23.9f, -270.6f)
                lineToRelative(0f, -2.6f)
                curveToRelative(0f, -37.6f, -30.4f, -68f, -68f, -68f)
                reflectiveCurveToRelative(-68f, 30.4f, -68f, 68f)
                lineToRelative(0f, 4f)
                curveToRelative(0f, 3.7f, 0.3f, 7.3f, 0.8f, 11f)
                lineToRelative(29.7f, 193.4f)
                curveToRelative(0.9f, 6.1f, 1.4f, 12.2f, 1.4f, 18.4f)
                lineToRelative(0f, 9.2f)
                curveToRelative(0f, 61.9f, -50.1f, 112f, -112f, 112f)
                reflectiveCurveTo(0f, 429.9f, 0f, 368f)
                reflectiveCurveTo(50.1f, 256f, 112f, 256f)
                curveToRelative(11.7f, 0f, 23f, 1.8f, 33.7f, 5.1f)
                lineTo(129.6f, 156.7f)
                curveToRelative(-1.1f, -6.8f, -1.6f, -13.8f, -1.6f, -20.7f)
                lineToRelative(0f, -4f)
                curveTo(128f, 59.1f, 187.1f, 0f, 260f, 0f)
                close()
                moveTo(112f, 320f)
                arcToRelative(48f, 48f, 0f, true, false, 0f, 96f)
                arcToRelative(48f, 48f, 0f, true, false, 0f, -96f)
                close()
            }
        }.build()
        return _Leo!!
    }

@Suppress("ObjectPropertyName")
private var _Leo: ImageVector? = null
