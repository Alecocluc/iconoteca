package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Wallet: ImageVector
    get() {
        if (_Wallet != null) {
            return _Wallet!!
        }
        _Wallet = ImageVector.Builder(
            name = "Wallet",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 800f)
                quadTo(174f, 800f, 127f, 753f)
                quadTo(80f, 706f, 80f, 640f)
                lineTo(80f, 320f)
                quadTo(80f, 254f, 127f, 207f)
                quadTo(174f, 160f, 240f, 160f)
                lineTo(720f, 160f)
                quadTo(786f, 160f, 833f, 207f)
                quadTo(880f, 254f, 880f, 320f)
                lineTo(880f, 640f)
                quadTo(880f, 706f, 833f, 753f)
                quadTo(786f, 800f, 720f, 800f)
                lineTo(240f, 800f)
                close()
                moveTo(240f, 330f)
                lineTo(720f, 330f)
                quadTo(749f, 330f, 774.5f, 339f)
                quadTo(800f, 348f, 820f, 365f)
                lineTo(820f, 320f)
                quadTo(820f, 278f, 791f, 249f)
                quadTo(762f, 220f, 720f, 220f)
                lineTo(240f, 220f)
                quadTo(198f, 220f, 169f, 249f)
                quadTo(140f, 278f, 140f, 320f)
                lineTo(140f, 365f)
                quadTo(160f, 348f, 185.5f, 339f)
                quadTo(211f, 330f, 240f, 330f)
                close()
                moveTo(143f, 466f)
                lineTo(620f, 581f)
                quadTo(627f, 583f, 634.5f, 581.5f)
                quadTo(642f, 580f, 647f, 575f)
                lineTo(807f, 441f)
                quadTo(794f, 418f, 771f, 404f)
                quadTo(748f, 390f, 720f, 390f)
                lineTo(240f, 390f)
                quadTo(205f, 390f, 178f, 411.5f)
                quadTo(151f, 433f, 143f, 466f)
                close()
            }
        }.build()
        return _Wallet!!
    }

@Suppress("ObjectPropertyName")
private var _Wallet: ImageVector? = null
