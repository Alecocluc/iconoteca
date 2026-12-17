package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.YoutubeSearchedFor: ImageVector
    get() {
        if (_YoutubeSearchedFor != null) {
            return _YoutubeSearchedFor!!
        }
        _YoutubeSearchedFor = ImageVector.Builder(
            name = "YoutubeSearchedFor",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(435f, 631f)
                quadTo(384f, 631f, 340.5f, 613.5f)
                quadTo(297f, 596f, 262f, 565f)
                quadTo(252f, 556f, 251.5f, 542.5f)
                quadTo(251f, 529f, 260f, 520f)
                quadTo(269f, 511f, 281.5f, 512f)
                quadTo(294f, 513f, 303f, 521f)
                quadTo(329f, 544f, 362.5f, 557.5f)
                quadTo(396f, 571f, 434f, 571f)
                quadTo(515f, 571f, 572f, 513.5f)
                quadTo(629f, 456f, 629f, 375f)
                quadTo(629f, 294f, 572f, 236.5f)
                quadTo(515f, 179f, 434f, 179f)
                quadTo(352f, 179f, 294.5f, 236.5f)
                quadTo(237f, 294f, 237f, 375f)
                lineTo(279f, 332f)
                quadTo(288f, 323f, 300f, 322.5f)
                quadTo(312f, 322f, 321f, 331f)
                quadTo(330f, 340f, 330f, 352.5f)
                quadTo(330f, 365f, 321f, 374f)
                lineTo(232f, 464f)
                quadTo(223f, 473f, 211f, 473f)
                quadTo(199f, 473f, 190f, 464f)
                lineTo(100f, 374f)
                quadTo(91f, 365f, 91.5f, 352.5f)
                quadTo(92f, 340f, 101f, 331f)
                quadTo(110f, 322f, 122.5f, 322f)
                quadTo(135f, 322f, 144f, 331f)
                lineTo(178f, 366f)
                quadTo(182f, 263f, 255f, 191f)
                quadTo(328f, 119f, 434f, 119f)
                quadTo(540f, 119f, 614.5f, 194f)
                quadTo(689f, 269f, 689f, 375f)
                quadTo(689f, 418f, 675f, 458f)
                quadTo(661f, 498f, 633f, 533f)
                lineTo(853f, 751f)
                quadTo(862f, 760f, 862f, 773f)
                quadTo(862f, 786f, 853f, 795f)
                quadTo(844f, 804f, 831f, 804f)
                quadTo(818f, 804f, 809f, 795f)
                lineTo(590f, 576f)
                quadTo(560f, 602f, 520f, 616.5f)
                quadTo(480f, 631f, 435f, 631f)
                close()
            }
        }.build()
        return _YoutubeSearchedFor!!
    }

@Suppress("ObjectPropertyName")
private var _YoutubeSearchedFor: ImageVector? = null
