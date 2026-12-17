package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.BidLandscapeDisabled: ImageVector
    get() {
        if (_BidLandscapeDisabled != null) {
            return _BidLandscapeDisabled!!
        }
        _BidLandscapeDisabled = ImageVector.Builder(
            name = "BidLandscapeDisabled",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(747f, 840f)
                lineTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 213f)
                lineTo(41f, 134f)
                quadTo(32f, 125f, 32f, 113f)
                quadTo(32f, 101f, 41f, 92f)
                quadTo(50f, 83f, 62f, 83f)
                quadTo(74f, 83f, 83f, 92f)
                lineTo(873f, 882f)
                quadTo(882f, 891f, 882f, 903f)
                quadTo(882f, 915f, 873f, 924f)
                quadTo(864f, 933f, 852f, 933f)
                quadTo(840f, 933f, 831f, 924f)
                lineTo(747f, 840f)
                close()
                moveTo(840f, 180f)
                lineTo(840f, 692f)
                quadTo(840f, 712f, 821.5f, 719.5f)
                quadTo(803f, 727f, 789f, 713f)
                lineTo(640f, 564f)
                lineTo(771f, 433f)
                quadTo(782f, 422f, 780.5f, 410.5f)
                quadTo(779f, 399f, 771f, 391f)
                quadTo(763f, 383f, 751.5f, 381f)
                quadTo(740f, 379f, 729f, 390f)
                lineTo(598f, 521f)
                lineTo(247f, 171f)
                quadTo(233f, 157f, 241f, 138.5f)
                quadTo(249f, 120f, 269f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                close()
                moveTo(365f, 485f)
                lineTo(529f, 649f)
                quadTo(534f, 654f, 542f, 654f)
                quadTo(550f, 654f, 555f, 649f)
                lineTo(336f, 429f)
                lineTo(189f, 576f)
                quadTo(178f, 587f, 179.5f, 599f)
                quadTo(181f, 611f, 189f, 619f)
                quadTo(197f, 627f, 208.5f, 628.5f)
                quadTo(220f, 630f, 231f, 619f)
                lineTo(365f, 485f)
                close()
            }
        }.build()
        return _BidLandscapeDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _BidLandscapeDisabled: ImageVector? = null
