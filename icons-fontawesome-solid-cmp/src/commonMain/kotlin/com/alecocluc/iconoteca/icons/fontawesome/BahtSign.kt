package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BahtSign: ImageVector
    get() {
        if (_BahtSign != null) {
            return _BahtSign!!
        }
        _BahtSign = ImageVector.Builder(
            name = "BahtSign",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(136f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 40f)
                lineToRelative(-74.4f, 0f)
                curveTo(16.8f, 64f, 0f, 80.8f, 0f, 101.6f)
                lineTo(0f, 406.3f)
                curveToRelative(0f, 23f, 18.7f, 41.7f, 41.7f, 41.7f)
                lineToRelative(70.3f, 0f)
                lineToRelative(0f, 40f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -40f)
                lineToRelative(48f, 0f)
                curveToRelative(61.9f, 0f, 112f, -50.1f, 112f, -112f)
                curveToRelative(0f, -40.1f, -21.1f, -75.3f, -52.7f, -95.1f)
                curveToRelative(13.1f, -18.3f, 20.7f, -40.7f, 20.7f, -64.9f)
                curveToRelative(0f, -61.9f, -50.1f, -112f, -112f, -112f)
                lineToRelative(-16f, 0f)
                lineToRelative(0f, -40f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                close()
                moveTo(112f, 128f)
                lineToRelative(0f, 96f)
                lineToRelative(-48f, 0f)
                lineToRelative(0f, -96f)
                lineToRelative(48f, 0f)
                close()
                moveToRelative(48f, 96f)
                lineToRelative(0f, -96f)
                lineToRelative(16f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                reflectiveCurveToRelative(-21.5f, 48f, -48f, 48f)
                lineToRelative(-16f, 0f)
                close()
                moveToRelative(-48f, 64f)
                lineToRelative(0f, 96f)
                lineToRelative(-48f, 0f)
                lineToRelative(0f, -96f)
                lineToRelative(48f, 0f)
                close()
                moveToRelative(48f, 96f)
                lineToRelative(0f, -96f)
                lineToRelative(48f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                reflectiveCurveToRelative(-21.5f, 48f, -48f, 48f)
                lineToRelative(-48f, 0f)
                close()
            }
        }.build()
        return _BahtSign!!
    }

@Suppress("ObjectPropertyName")
private var _BahtSign: ImageVector? = null
