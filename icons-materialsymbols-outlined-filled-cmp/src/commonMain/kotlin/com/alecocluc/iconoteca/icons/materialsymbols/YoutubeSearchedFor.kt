package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.YoutubeSearchedFor: ImageVector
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
                moveTo(831f, 817f)
                lineTo(590f, 576f)
                quadTo(560f, 602f, 520f, 616.5f)
                quadTo(480f, 631f, 435f, 631f)
                quadTo(375f, 631f, 324.5f, 607f)
                quadTo(274f, 583f, 239f, 542f)
                lineTo(282f, 499f)
                quadTo(309f, 532f, 348.5f, 551.5f)
                quadTo(388f, 571f, 434f, 571f)
                quadTo(515f, 571f, 572f, 513.5f)
                quadTo(629f, 456f, 629f, 375f)
                quadTo(629f, 294f, 572f, 236.5f)
                quadTo(515f, 179f, 434f, 179f)
                quadTo(352f, 179f, 294.5f, 236.5f)
                quadTo(237f, 294f, 237f, 375f)
                lineTo(300f, 310f)
                lineTo(343f, 353f)
                lineTo(211f, 485f)
                lineTo(79f, 353f)
                lineTo(122f, 310f)
                lineTo(178f, 366f)
                quadTo(182f, 263f, 255f, 191f)
                quadTo(328f, 119f, 434f, 119f)
                quadTo(540f, 119f, 614.5f, 194f)
                quadTo(689f, 269f, 689f, 375f)
                quadTo(689f, 418f, 675f, 458f)
                quadTo(661f, 498f, 633f, 533f)
                lineTo(875f, 773f)
                lineTo(831f, 817f)
                close()
            }
        }.build()
        return _YoutubeSearchedFor!!
    }

@Suppress("ObjectPropertyName")
private var _YoutubeSearchedFor: ImageVector? = null
