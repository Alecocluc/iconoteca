package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.JugDetergent: ImageVector
    get() {
        if (_JugDetergent != null) {
            return _JugDetergent!!
        }
        _JugDetergent = ImageVector.Builder(
            name = "JugDetergent",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 24f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                lineToRelative(80f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 24f)
                lineToRelative(8f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineTo(88f, 96f)
                curveTo(74.7f, 96f, 64f, 85.3f, 64f, 72f)
                reflectiveCurveTo(74.7f, 48f, 88f, 48f)
                lineToRelative(8f, 0f)
                lineToRelative(0f, -24f)
                close()
                moveTo(0f, 256f)
                curveToRelative(0f, -70.7f, 57.3f, -128f, 128f, -128f)
                lineToRelative(128f, 0f)
                curveToRelative(70.7f, 0f, 128f, 57.3f, 128f, 128f)
                lineToRelative(0f, 192f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 512f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 256f)
                close()
                moveToRelative(256f, 0f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                reflectiveCurveToRelative(-32f, 14.3f, -32f, 32f)
                close()
            }
        }.build()
        return _JugDetergent!!
    }

@Suppress("ObjectPropertyName")
private var _JugDetergent: ImageVector? = null
