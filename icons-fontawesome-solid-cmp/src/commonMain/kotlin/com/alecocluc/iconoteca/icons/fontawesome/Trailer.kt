package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Trailer: ImageVector
    get() {
        if (_Trailer != null) {
            return _Trailer!!
        }
        _Trailer = ImageVector.Builder(
            name = "Trailer",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 96f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                lineToRelative(384f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 256f)
                lineToRelative(64f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-296.4f, 0f)
                curveToRelative(0.2f, 2.6f, 0.4f, 5.3f, 0.4f, 8f)
                curveToRelative(0f, 48.6f, -39.4f, 88f, -88f, 88f)
                reflectiveCurveToRelative(-88f, -39.4f, -88f, -88f)
                curveToRelative(0f, -2.7f, 0.1f, -5.4f, 0.4f, -8f)
                lineTo(96f, 416f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(32f, 96f)
                close()
                moveToRelative(408f, 16f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 160f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -160f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                close()
                moveTo(112f, 136f)
                lineToRelative(0f, 160f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -160f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                close()
                moveToRelative(176f, -24f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 160f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -160f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                close()
                moveTo(264f, 424f)
                arcToRelative(40f, 40f, 0f, true, false, -80f, 0f)
                arcToRelative(40f, 40f, 0f, true, false, 80f, 0f)
                close()
            }
        }.build()
        return _Trailer!!
    }

@Suppress("ObjectPropertyName")
private var _Trailer: ImageVector? = null
