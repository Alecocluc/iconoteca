package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CurrencyBitcoin: ImageVector
    get() {
        if (_CurrencyBitcoin != null) {
            return _CurrencyBitcoin!!
        }
        _CurrencyBitcoin = ImageVector.Builder(
            name = "CurrencyBitcoin",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(370f, 840f)
                lineTo(370f, 750f)
                lineTo(240f, 750f)
                lineTo(240f, 690f)
                lineTo(330f, 690f)
                lineTo(330f, 270f)
                lineTo(240f, 270f)
                lineTo(240f, 210f)
                lineTo(370f, 210f)
                lineTo(370f, 120f)
                lineTo(430f, 120f)
                lineTo(430f, 210f)
                lineTo(540f, 210f)
                lineTo(540f, 120f)
                lineTo(600f, 120f)
                lineTo(600f, 213f)
                quadTo(654f, 224f, 687f, 266f)
                quadTo(720f, 308f, 720f, 360f)
                quadTo(720f, 388f, 709f, 415.5f)
                quadTo(698f, 443f, 677f, 465f)
                quadTo(716f, 485f, 738f, 521.5f)
                quadTo(760f, 558f, 760f, 600f)
                quadTo(760f, 662f, 716.5f, 706f)
                quadTo(673f, 750f, 610f, 750f)
                lineTo(600f, 750f)
                lineTo(600f, 840f)
                lineTo(540f, 840f)
                lineTo(540f, 750f)
                lineTo(430f, 750f)
                lineTo(430f, 840f)
                lineTo(370f, 840f)
                close()
                moveTo(390f, 450f)
                lineTo(570f, 450f)
                quadTo(608f, 450f, 634f, 423.5f)
                quadTo(660f, 397f, 660f, 360f)
                quadTo(660f, 322f, 634f, 296f)
                quadTo(608f, 270f, 570f, 270f)
                lineTo(390f, 270f)
                lineTo(390f, 450f)
                close()
                moveTo(390f, 690f)
                lineTo(610f, 690f)
                quadTo(648f, 690f, 674f, 663.5f)
                quadTo(700f, 637f, 700f, 600f)
                quadTo(700f, 562f, 674f, 536f)
                quadTo(648f, 510f, 610f, 510f)
                lineTo(390f, 510f)
                lineTo(390f, 690f)
                close()
            }
        }.build()
        return _CurrencyBitcoin!!
    }

@Suppress("ObjectPropertyName")
private var _CurrencyBitcoin: ImageVector? = null
