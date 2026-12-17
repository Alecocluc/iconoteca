package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ManatSign: ImageVector
    get() {
        if (_ManatSign != null) {
            return _ManatSign!!
        }
        _ManatSign = ImageVector.Builder(
            name = "ManatSign",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 32f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 41.5f)
                curveTo(73.3f, 109.3f, 0f, 190.1f, 0f, 288f)
                lineTo(0f, 448f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -160f)
                curveToRelative(0f, -62.5f, 44.8f, -114.5f, 104f, -125.8f)
                lineTo(168f, 456f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -293.8f)
                curveToRelative(59.2f, 11.2f, 104f, 63.3f, 104f, 125.8f)
                lineToRelative(0f, 160f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -160f)
                curveToRelative(0f, -97.9f, -73.3f, -178.7f, -168f, -190.5f)
                lineTo(216f, 56f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                close()
            }
        }.build()
        return _ManatSign!!
    }

@Suppress("ObjectPropertyName")
private var _ManatSign: ImageVector? = null
