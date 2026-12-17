package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.NairaSign: ImageVector
    get() {
        if (_NairaSign != null) {
            return _NairaSign!!
        }
        _NairaSign = ImageVector.Builder(
            name = "NairaSign",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(122.6f, 46.3f)
                curveToRelative(-7.8f, -11.7f, -22.4f, -17f, -35.9f, -12.9f)
                reflectiveCurveTo(64f, 49.9f, 64f, 64f)
                lineToRelative(0f, 192f)
                lineToRelative(-32f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, 144f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -144f)
                lineToRelative(89.5f, 0f)
                lineToRelative(107.8f, 161.8f)
                curveToRelative(7.8f, 11.7f, 22.4f, 17f, 35.9f, 12.9f)
                reflectiveCurveTo(384f, 462.1f, 384f, 448f)
                lineToRelative(0f, -144f)
                lineToRelative(32f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, -192f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 192f)
                lineToRelative(-57.5f, 0f)
                lineToRelative(-139.8f, -209.7f)
                close()
                moveTo(294.5f, 304f)
                lineToRelative(25.5f, 0f)
                lineToRelative(0f, 38.3f)
                lineToRelative(-25.5f, -38.3f)
                close()
                moveTo(185.5f, 256f)
                lineToRelative(-57.5f, 0f)
                lineToRelative(0f, -86.3f)
                lineToRelative(57.5f, 86.3f)
                close()
            }
        }.build()
        return _NairaSign!!
    }

@Suppress("ObjectPropertyName")
private var _NairaSign: ImageVector? = null
