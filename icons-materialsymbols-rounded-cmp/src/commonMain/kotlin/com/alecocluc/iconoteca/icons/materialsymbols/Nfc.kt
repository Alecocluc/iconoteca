package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Nfc: ImageVector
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
                quadTo(702.75f, 720f, 711.38f, 711.37f)
                quadTo(720f, 702.75f, 720f, 690f)
                lineTo(720f, 270f)
                quadTo(720f, 257.25f, 711.38f, 248.62f)
                quadTo(702.75f, 240f, 690f, 240f)
                lineTo(510f, 240f)
                quadTo(484f, 240f, 467f, 257f)
                quadTo(450f, 274f, 450f, 300f)
                lineTo(450f, 428f)
                quadTo(435f, 436.56f, 427.5f, 449.78f)
                quadTo(420f, 463f, 420f, 480f)
                quadTo(420f, 506f, 437f, 523f)
                quadTo(454f, 540f, 480f, 540f)
                quadTo(506f, 540f, 523f, 523f)
                quadTo(540f, 506f, 540f, 480f)
                quadTo(540f, 462.65f, 532f, 449.82f)
                quadTo(524f, 437f, 510f, 428f)
                lineTo(510f, 300f)
                lineTo(660f, 300f)
                lineTo(660f, 660f)
                lineTo(300f, 660f)
                lineTo(300f, 300f)
                lineTo(383f, 300f)
                quadTo(395.75f, 300f, 404.38f, 291.32f)
                quadTo(413f, 282.65f, 413f, 269.82f)
                quadTo(413f, 257f, 404.38f, 248.5f)
                quadTo(395.75f, 240f, 383f, 240f)
                lineTo(270f, 240f)
                quadTo(257.25f, 240f, 248.63f, 248.62f)
                quadTo(240f, 257.25f, 240f, 270f)
                lineTo(240f, 690f)
                quadTo(240f, 702.75f, 248.63f, 711.37f)
                quadTo(257.25f, 720f, 270f, 720f)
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
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(180f, 180f)
                close()
            }
        }.build()
        return _Nfc!!
    }

@Suppress("ObjectPropertyName")
private var _Nfc: ImageVector? = null
