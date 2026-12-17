package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Nfc: ImageVector
    get() {
        if (_Nfc != null) {
            return _Nfc!!
        }
        _Nfc = ImageVector.Builder(
            name = "Nfc",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(690f, 720f)
                quadTo(703f, 720f, 711.5f, 711.5f)
                quadTo(720f, 703f, 720f, 690f)
                lineTo(720f, 270f)
                quadTo(720f, 257f, 711.5f, 248.5f)
                quadTo(703f, 240f, 690f, 240f)
                lineTo(510f, 240f)
                quadTo(484f, 240f, 467f, 257f)
                quadTo(450f, 274f, 450f, 300f)
                lineTo(450f, 428f)
                quadTo(435f, 437f, 427.5f, 450f)
                quadTo(420f, 463f, 420f, 480f)
                quadTo(420f, 506f, 437f, 523f)
                quadTo(454f, 540f, 480f, 540f)
                quadTo(506f, 540f, 523f, 523f)
                quadTo(540f, 506f, 540f, 480f)
                quadTo(540f, 463f, 532f, 450f)
                quadTo(524f, 437f, 510f, 428f)
                lineTo(510f, 300f)
                lineTo(660f, 300f)
                lineTo(660f, 660f)
                lineTo(300f, 660f)
                lineTo(300f, 300f)
                lineTo(383f, 300f)
                quadTo(396f, 300f, 404.5f, 291.5f)
                quadTo(413f, 283f, 413f, 270f)
                quadTo(413f, 257f, 404.5f, 248.5f)
                quadTo(396f, 240f, 383f, 240f)
                lineTo(270f, 240f)
                quadTo(257f, 240f, 248.5f, 248.5f)
                quadTo(240f, 257f, 240f, 270f)
                lineTo(240f, 690f)
                quadTo(240f, 703f, 248.5f, 711.5f)
                quadTo(257f, 720f, 270f, 720f)
                lineTo(690f, 720f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
            }
        }.build()
        return _Nfc!!
    }

@Suppress("ObjectPropertyName")
private var _Nfc: ImageVector? = null
