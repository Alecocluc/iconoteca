package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.KipSign: ImageVector
    get() {
        if (_KipSign != null) {
            return _KipSign!!
        }
        _KipSign = ImageVector.Builder(
            name = "KipSign",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(340.8f, 88.3f)
                curveToRelative(13.4f, -11.5f, 15f, -31.7f, 3.5f, -45.1f)
                reflectiveCurveToRelative(-31.7f, -15f, -45.1f, -3.5f)
                lineTo(128f, 186.4f)
                lineTo(128f, 64f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveTo(64f, 46.3f, 64f, 64f)
                lineToRelative(0f, 168f)
                lineToRelative(-32f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, 168f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -122.4f)
                lineToRelative(171.2f, 146.7f)
                curveToRelative(13.4f, 11.5f, 33.6f, 9.9f, 45.1f, -3.5f)
                reflectiveCurveToRelative(9.9f, -33.6f, -3.5f, -45.1f)
                lineTo(173.2f, 280f)
                lineTo(352f, 280f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineTo(173.2f, 232f)
                lineTo(340.8f, 88.3f)
                close()
            }
        }.build()
        return _KipSign!!
    }

@Suppress("ObjectPropertyName")
private var _KipSign: ImageVector? = null
