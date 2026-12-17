package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ToggleOff: ImageVector
    get() {
        if (_ToggleOff != null) {
            return _ToggleOff!!
        }
        _ToggleOff = ImageVector.Builder(
            name = "ToggleOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 720f)
                quadTo(180f, 720f, 110f, 650f)
                quadTo(40f, 580f, 40f, 480f)
                quadTo(40f, 380f, 110f, 310f)
                quadTo(180f, 240f, 280f, 240f)
                lineTo(680f, 240f)
                quadTo(780f, 240f, 850f, 310f)
                quadTo(920f, 380f, 920f, 480f)
                quadTo(920f, 580f, 850f, 650f)
                quadTo(780f, 720f, 680f, 720f)
                lineTo(280f, 720f)
                close()
                moveTo(280f, 660f)
                lineTo(680f, 660f)
                quadTo(755f, 660f, 807.5f, 607.5f)
                quadTo(860f, 555f, 860f, 480f)
                quadTo(860f, 405f, 807.5f, 352.5f)
                quadTo(755f, 300f, 680f, 300f)
                lineTo(280f, 300f)
                quadTo(205f, 300f, 152.5f, 352.5f)
                quadTo(100f, 405f, 100f, 480f)
                quadTo(100f, 555f, 152.5f, 607.5f)
                quadTo(205f, 660f, 280f, 660f)
                close()
                moveTo(350.5f, 551.5f)
                quadTo(380f, 522f, 380f, 480f)
                quadTo(380f, 438f, 350.5f, 408.5f)
                quadTo(321f, 379f, 279f, 379f)
                quadTo(237f, 379f, 207.5f, 408.5f)
                quadTo(178f, 438f, 178f, 480f)
                quadTo(178f, 522f, 207.5f, 551.5f)
                quadTo(237f, 581f, 279f, 581f)
                quadTo(321f, 581f, 350.5f, 551.5f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _ToggleOff!!
    }

@Suppress("ObjectPropertyName")
private var _ToggleOff: ImageVector? = null
