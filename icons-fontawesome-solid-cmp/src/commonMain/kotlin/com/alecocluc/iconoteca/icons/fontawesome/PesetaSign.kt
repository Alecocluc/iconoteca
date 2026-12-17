package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PesetaSign: ImageVector
    get() {
        if (_PesetaSign != null) {
            return _PesetaSign!!
        }
        _PesetaSign = ImageVector.Builder(
            name = "PesetaSign",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(112f, 32f)
                curveTo(94.3f, 32f, 80f, 46.3f, 80f, 64f)
                lineToRelative(0f, 104f)
                lineToRelative(-24f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(24f, 0f)
                lineToRelative(0f, 232f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -96f)
                lineToRelative(96f, 0f)
                curveToRelative(80.2f, 0f, 146.6f, -59f, 158.2f, -136f)
                lineToRelative(25.8f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-25.8f, 0f)
                curveTo(386.6f, 91f, 320.2f, 32f, 240f, 32f)
                lineTo(112f, 32f)
                close()
                moveTo(333f, 168f)
                lineToRelative(-189f, 0f)
                lineToRelative(0f, -72f)
                lineToRelative(96f, 0f)
                curveToRelative(44.7f, 0f, 82.3f, 30.6f, 93f, 72f)
                close()
                moveTo(144f, 216f)
                lineToRelative(189f, 0f)
                curveToRelative(-10.7f, 41.4f, -48.2f, 72f, -93f, 72f)
                lineToRelative(-96f, 0f)
                lineToRelative(0f, -72f)
                close()
            }
        }.build()
        return _PesetaSign!!
    }

@Suppress("ObjectPropertyName")
private var _PesetaSign: ImageVector? = null
