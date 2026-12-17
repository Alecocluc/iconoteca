package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.NfcOff: ImageVector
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
                moveTo(120f, 840f)
                lineTo(120f, 206f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(876f, 876f)
                lineTo(833f, 919f)
                lineTo(754f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(240f, 720f)
                lineTo(634f, 720f)
                lineTo(574f, 660f)
                lineTo(300f, 660f)
                lineTo(300f, 386f)
                lineTo(240f, 326f)
                lineTo(240f, 720f)
                close()
                moveTo(840f, 755f)
                lineTo(720f, 635f)
                lineTo(720f, 240f)
                lineTo(450f, 240f)
                lineTo(450f, 365f)
                lineTo(205f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 755f)
                close()
                moveTo(660f, 575f)
                lineTo(510f, 425f)
                lineTo(510f, 300f)
                lineTo(660f, 300f)
                lineTo(660f, 575f)
                close()
            }
        }.build()
        return _NfcOff!!
    }

@Suppress("ObjectPropertyName")
private var _NfcOff: ImageVector? = null
