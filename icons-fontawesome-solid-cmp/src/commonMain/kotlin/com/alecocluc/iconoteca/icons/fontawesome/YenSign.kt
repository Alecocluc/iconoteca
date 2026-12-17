package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.YenSign: ImageVector
    get() {
        if (_YenSign != null) {
            return _YenSign!!
        }
        _YenSign = ImageVector.Builder(
            name = "YenSign",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(74.9f, 46.7f)
                curveToRelative(-9.6f, -14.9f, -29.4f, -19.2f, -44.2f, -9.6f)
                reflectiveCurveTo(11.5f, 66.4f, 21.1f, 81.3f)
                lineTo(143.7f, 272f)
                lineTo(88f, 272f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(72f, 0f)
                lineToRelative(0f, 32f)
                lineToRelative(-72f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(72f, 0f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -48f)
                lineToRelative(72f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-72f, 0f)
                lineToRelative(0f, -32f)
                lineToRelative(72f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-55.7f, 0f)
                lineToRelative(122.6f, -190.7f)
                curveToRelative(9.6f, -14.9f, 5.3f, -34.7f, -9.6f, -44.2f)
                reflectiveCurveToRelative(-34.7f, -5.3f, -44.2f, 9.6f)
                lineTo(192f, 228.8f)
                lineTo(74.9f, 46.7f)
                close()
            }
        }.build()
        return _YenSign!!
    }

@Suppress("ObjectPropertyName")
private var _YenSign: ImageVector? = null
