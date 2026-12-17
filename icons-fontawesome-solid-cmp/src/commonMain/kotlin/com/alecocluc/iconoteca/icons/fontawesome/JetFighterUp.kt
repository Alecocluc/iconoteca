package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.JetFighterUp: ImageVector
    get() {
        if (_JetFighterUp != null) {
            return _JetFighterUp!!
        }
        _JetFighterUp = ImageVector.Builder(
            name = "JetFighterUp",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(206.8f, 47.8f)
                curveTo(202.3f, 58.5f, 200f, 70f, 200f, 81.6f)
                lineToRelative(0f, 100.4f)
                lineToRelative(-152f, 114f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveTo(0f, 234.7f, 0f, 248f)
                lineTo(0f, 392f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -8f)
                lineToRelative(152f, 0f)
                lineToRelative(0f, 54.4f)
                lineToRelative(-66f, 52.8f)
                curveToRelative(-3.8f, 3f, -6f, 7.6f, -6f, 12.5f)
                lineToRelative(0f, 24.3f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(88f, 0f)
                lineToRelative(0f, -40f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                reflectiveCurveToRelative(24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 40f)
                lineToRelative(88f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -24.3f)
                curveToRelative(0f, -4.9f, -2.2f, -9.5f, -6f, -12.5f)
                lineToRelative(-66f, -52.8f)
                lineToRelative(0f, -54.4f)
                lineToRelative(152f, 0f)
                lineToRelative(0f, 8f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -144f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 48f)
                lineToRelative(-152f, -114f)
                lineToRelative(0f, -100.4f)
                curveToRelative(0f, -11.6f, -2.3f, -23.1f, -6.8f, -33.8f)
                lineToRelative(-27.1f, -65f)
                curveTo(274.4f, -26.2f, 265.7f, -32f, 256f, -32f)
                reflectiveCurveToRelative(-18.4f, 5.8f, -22.2f, 14.8f)
                lineToRelative(-27.1f, 65f)
                close()
            }
        }.build()
        return _JetFighterUp!!
    }

@Suppress("ObjectPropertyName")
private var _JetFighterUp: ImageVector? = null
