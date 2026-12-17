package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.NfcOff: ImageVector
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
                lineTo(47f, 133f)
                quadTo(38f, 124f, 38f, 111.5f)
                quadTo(38f, 99f, 47f, 90f)
                quadTo(56f, 81f, 68.5f, 81f)
                quadTo(81f, 81f, 90f, 90f)
                lineTo(855f, 855f)
                quadTo(864f, 864f, 864f, 876f)
                quadTo(864f, 888f, 855f, 897f)
                quadTo(846f, 906f, 833.5f, 906f)
                quadTo(821f, 906f, 812f, 897f)
                lineTo(754f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(240f, 326f)
                lineTo(240f, 690f)
                quadTo(240f, 703f, 248.5f, 711.5f)
                quadTo(257f, 720f, 270f, 720f)
                lineTo(634f, 720f)
                lineTo(574f, 660f)
                lineTo(300f, 660f)
                lineTo(300f, 386f)
                lineTo(240f, 326f)
                close()
                moveTo(840f, 180f)
                lineTo(840f, 683f)
                quadTo(840f, 703f, 821.5f, 710.5f)
                quadTo(803f, 718f, 789f, 704f)
                lineTo(720f, 635f)
                lineTo(720f, 270f)
                quadTo(720f, 257f, 711.5f, 248.5f)
                quadTo(703f, 240f, 690f, 240f)
                lineTo(510f, 240f)
                quadTo(484f, 240f, 467f, 257f)
                quadTo(450f, 274f, 450f, 300f)
                lineTo(450f, 365f)
                lineTo(256f, 171f)
                quadTo(242f, 157f, 249.5f, 138.5f)
                quadTo(257f, 120f, 277f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                close()
                moveTo(660f, 300f)
                lineTo(660f, 575f)
                lineTo(510f, 425f)
                lineTo(510f, 300f)
                lineTo(660f, 300f)
                close()
            }
        }.build()
        return _NfcOff!!
    }

@Suppress("ObjectPropertyName")
private var _NfcOff: ImageVector? = null
