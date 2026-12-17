package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.JetFighter: ImageVector
    get() {
        if (_JetFighter != null) {
            return _JetFighter!!
        }
        _JetFighter = ImageVector.Builder(
            name = "JetFighter",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(496.2f, 206.8f)
                curveToRelative(-10.7f, -4.5f, -22.2f, -6.8f, -33.8f, -6.8f)
                lineTo(362f, 200f)
                lineTo(248f, 48f)
                lineTo(296f, 48f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveTo(309.3f, 0f, 296f, 0f)
                lineTo(152f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(8f, 0f)
                lineToRelative(0f, 152f)
                lineToRelative(-54.4f, 0f)
                lineToRelative(-52.8f, -66f)
                curveToRelative(-3f, -3.8f, -7.6f, -6f, -12.5f, -6f)
                lineTo(16f, 128f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 88f)
                lineToRelative(40f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-40f, 0f)
                lineToRelative(0f, 88f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(24.3f, 0f)
                curveToRelative(4.9f, 0f, 9.5f, -2.2f, 12.5f, -6f)
                lineToRelative(52.8f, -66f)
                lineToRelative(54.4f, 0f)
                lineToRelative(0f, 152f)
                lineToRelative(-8f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(144f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-48f, 0f)
                lineToRelative(114f, -152f)
                lineToRelative(100.4f, 0f)
                curveToRelative(11.6f, 0f, 23.1f, -2.3f, 33.8f, -6.8f)
                lineToRelative(65f, -27.1f)
                curveToRelative(8.9f, -3.7f, 14.8f, -12.5f, 14.8f, -22.2f)
                reflectiveCurveToRelative(-5.8f, -18.4f, -14.8f, -22.2f)
                lineToRelative(-65f, -27.1f)
                close()
            }
        }.build()
        return _JetFighter!!
    }

@Suppress("ObjectPropertyName")
private var _JetFighter: ImageVector? = null
