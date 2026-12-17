package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.EuroSign: ImageVector
    get() {
        if (_EuroSign != null) {
            return _EuroSign!!
        }
        _EuroSign = ImageVector.Builder(
            name = "EuroSign",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(73.3f, 192f)
                curveTo(100.8f, 99.5f, 186.5f, 32f, 288f, 32f)
                lineToRelative(64f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-64f, 0f)
                curveToRelative(-65.6f, 0f, -122f, 39.5f, -146.7f, 96f)
                lineTo(272f, 192f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-143.2f, 0f)
                curveToRelative(-0.5f, 5.3f, -0.8f, 10.6f, -0.8f, 16f)
                reflectiveCurveToRelative(0.3f, 10.7f, 0.8f, 16f)
                lineTo(272f, 272f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-130.7f, 0f)
                curveToRelative(24.7f, 56.5f, 81.1f, 96f, 146.7f, 96f)
                lineToRelative(64f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-64f, 0f)
                curveToRelative(-101.5f, 0f, -187.2f, -67.5f, -214.7f, -160f)
                lineTo(40f, 320f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                lineToRelative(24.6f, 0f)
                curveToRelative(-0.7f, -10.5f, -0.7f, -21.5f, 0f, -32f)
                lineTo(40f, 240f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                lineToRelative(33.3f, 0f)
                close()
            }
        }.build()
        return _EuroSign!!
    }

@Suppress("ObjectPropertyName")
private var _EuroSign: ImageVector? = null
