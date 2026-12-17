package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DeviceThermostat: ImageVector
    get() {
        if (_DeviceThermostat != null) {
            return _DeviceThermostat!!
        }
        _DeviceThermostat = ImageVector.Builder(
            name = "DeviceThermostat",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(338.5f, 821.5f)
                quadTo(280f, 763f, 280f, 680f)
                quadTo(280f, 629f, 303f, 584f)
                quadTo(326f, 539f, 371f, 517f)
                lineTo(371f, 189f)
                quadTo(371f, 143.58f, 403f, 111.79f)
                quadTo(435f, 80f, 480f, 80f)
                quadTo(525f, 80f, 557f, 111.79f)
                quadTo(589f, 143.58f, 589f, 189f)
                lineTo(589f, 517f)
                quadTo(634f, 539f, 657f, 584f)
                quadTo(680f, 629f, 680f, 680f)
                quadTo(680f, 763f, 621.5f, 821.5f)
                quadTo(563f, 880f, 480f, 880f)
                quadTo(397f, 880f, 338.5f, 821.5f)
                close()
                moveTo(431f, 445f)
                lineTo(529f, 445f)
                lineTo(529f, 392f)
                lineTo(480f, 392f)
                lineTo(480f, 353f)
                lineTo(529f, 353f)
                lineTo(529f, 266f)
                lineTo(480f, 266f)
                lineTo(480f, 227.5f)
                lineTo(529f, 227.5f)
                lineTo(529f, 189f)
                quadTo(529f, 168.17f, 514.88f, 154.09f)
                quadTo(500.75f, 140f, 479.88f, 140f)
                quadTo(459f, 140f, 445f, 154.09f)
                quadTo(431f, 168.17f, 431f, 189f)
                lineTo(431f, 445f)
                close()
            }
        }.build()
        return _DeviceThermostat!!
    }

@Suppress("ObjectPropertyName")
private var _DeviceThermostat: ImageVector? = null
