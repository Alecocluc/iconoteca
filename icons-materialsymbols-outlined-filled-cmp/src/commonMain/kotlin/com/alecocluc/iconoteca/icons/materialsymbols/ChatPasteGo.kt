package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ChatPasteGo: ImageVector
    get() {
        if (_ChatPasteGo != null) {
            return _ChatPasteGo!!
        }
        _ChatPasteGo = ImageVector.Builder(
            name = "ChatPasteGo",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(720f, 836f)
                lineTo(678f, 794f)
                lineTo(751f, 720f)
                lineTo(570f, 720f)
                lineTo(570f, 660f)
                lineTo(751f, 660f)
                lineTo(678f, 586f)
                lineTo(720f, 544f)
                lineTo(866f, 690f)
                lineTo(720f, 836f)
                close()
                moveTo(280f, 380f)
                lineTo(600f, 380f)
                lineTo(600f, 320f)
                lineTo(280f, 320f)
                lineTo(280f, 380f)
                close()
                moveTo(280f, 550f)
                lineTo(480f, 550f)
                lineTo(480f, 490f)
                lineTo(280f, 490f)
                lineTo(280f, 550f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 220f)
                quadTo(120f, 195f, 137.5f, 177.5f)
                quadTo(155f, 160f, 180f, 160f)
                lineTo(700f, 160f)
                quadTo(725f, 160f, 742.5f, 177.5f)
                quadTo(760f, 195f, 760f, 220f)
                lineTo(760f, 443f)
                quadTo(750f, 441f, 740f, 440.5f)
                quadTo(730f, 440f, 720f, 440f)
                quadTo(625f, 440f, 552.5f, 513f)
                quadTo(480f, 586f, 480f, 680f)
                quadTo(480f, 690f, 480.5f, 700f)
                quadTo(481f, 710f, 483f, 720f)
                lineTo(240f, 720f)
                lineTo(120f, 840f)
                close()
            }
        }.build()
        return _ChatPasteGo!!
    }

@Suppress("ObjectPropertyName")
private var _ChatPasteGo: ImageVector? = null
