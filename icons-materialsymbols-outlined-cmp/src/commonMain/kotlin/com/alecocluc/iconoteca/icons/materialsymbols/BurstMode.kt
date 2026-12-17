package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.BurstMode: ImageVector
    get() {
        if (_BurstMode != null) {
            return _BurstMode!!
        }
        _BurstMode = ImageVector.Builder(
            name = "BurstMode",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 760f)
                lineTo(40f, 200f)
                lineTo(100f, 200f)
                lineTo(100f, 760f)
                lineTo(40f, 760f)
                close()
                moveTo(200f, 760f)
                lineTo(200f, 200f)
                lineTo(260f, 200f)
                lineTo(260f, 760f)
                lineTo(200f, 760f)
                close()
                moveTo(420f, 760f)
                quadTo(396f, 760f, 378f, 742f)
                quadTo(360f, 724f, 360f, 700f)
                lineTo(360f, 260f)
                quadTo(360f, 236f, 378f, 218f)
                quadTo(396f, 200f, 420f, 200f)
                lineTo(860f, 200f)
                quadTo(884f, 200f, 902f, 218f)
                quadTo(920f, 236f, 920f, 260f)
                lineTo(920f, 700f)
                quadTo(920f, 724f, 902f, 742f)
                quadTo(884f, 760f, 860f, 760f)
                lineTo(420f, 760f)
                close()
                moveTo(420f, 700f)
                lineTo(860f, 700f)
                lineTo(860f, 260f)
                lineTo(420f, 260f)
                lineTo(420f, 700f)
                close()
                moveTo(480f, 603f)
                lineTo(804f, 603f)
                lineTo(704f, 470f)
                lineTo(620f, 580f)
                lineTo(559f, 498f)
                lineTo(480f, 603f)
                close()
                moveTo(420f, 700f)
                lineTo(420f, 260f)
                lineTo(420f, 700f)
                close()
            }
        }.build()
        return _BurstMode!!
    }

@Suppress("ObjectPropertyName")
private var _BurstMode: ImageVector? = null
