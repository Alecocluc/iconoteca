package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.NfcOff: ImageVector
    get() {
        if (_NfcOff != null) {
            return _NfcOff!!
        }
        _NfcOff = ImageVector.Builder(
            name = "NfcOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 206f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(876f, 876f)
                lineTo(833f, 919f)
                lineTo(754f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(240f, 720f)
                lineTo(240f, 326f)
                lineTo(180f, 266f)
                lineTo(180f, 780f)
                lineTo(694f, 780f)
                lineTo(634f, 720f)
                lineTo(240f, 720f)
                close()
                moveTo(840f, 755f)
                lineTo(780f, 695f)
                lineTo(780f, 180f)
                lineTo(265f, 180f)
                lineTo(205f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 755f)
                close()
                moveTo(300f, 660f)
                lineTo(574f, 660f)
                lineTo(300f, 386f)
                lineTo(300f, 660f)
                close()
                moveTo(720f, 635f)
                lineTo(660f, 575f)
                lineTo(660f, 300f)
                lineTo(510f, 300f)
                lineTo(510f, 425f)
                lineTo(450f, 365f)
                lineTo(450f, 300f)
                quadTo(450f, 274f, 467f, 257f)
                quadTo(484f, 240f, 510f, 240f)
                lineTo(720f, 240f)
                lineTo(720f, 635f)
                close()
                moveTo(437f, 523f)
                close()
                moveTo(523f, 437f)
                close()
            }
        }.build()
        return _NfcOff!!
    }

@Suppress("ObjectPropertyName")
private var _NfcOff: ImageVector? = null
