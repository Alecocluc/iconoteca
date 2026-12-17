package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.StylusNote: ImageVector
    get() {
        if (_StylusNote != null) {
            return _StylusNote!!
        }
        _StylusNote = ImageVector.Builder(
            name = "StylusNote",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(499f, 701f)
                lineTo(863f, 338f)
                lineTo(782f, 258f)
                lineTo(419f, 621f)
                lineTo(499f, 701f)
                close()
                moveTo(100f, 611f)
                quadTo(100f, 642f, 123f, 661f)
                quadTo(146f, 680f, 194f, 687f)
                quadTo(206f, 689f, 213.5f, 698f)
                quadTo(221f, 707f, 220f, 719f)
                quadTo(219f, 732f, 210f, 740f)
                quadTo(201f, 748f, 189f, 746f)
                quadTo(116f, 735f, 78f, 701.5f)
                quadTo(40f, 668f, 40f, 611f)
                quadTo(40f, 551f, 91f, 513f)
                quadTo(142f, 475f, 233f, 467f)
                quadTo(277f, 463f, 298.5f, 451f)
                quadTo(320f, 439f, 320f, 418f)
                quadTo(320f, 392f, 297.5f, 377f)
                quadTo(275f, 362f, 224f, 354f)
                quadTo(211f, 352f, 203.5f, 343f)
                quadTo(196f, 334f, 197f, 321f)
                quadTo(198f, 308f, 208f, 300.5f)
                quadTo(218f, 293f, 230f, 295f)
                quadTo(304f, 307f, 342f, 337.5f)
                quadTo(380f, 368f, 380f, 418f)
                quadTo(380f, 464f, 342.5f, 493f)
                quadTo(305f, 522f, 238f, 527f)
                quadTo(169f, 532f, 134.5f, 553f)
                quadTo(100f, 574f, 100f, 611f)
                close()
                moveTo(518f, 767f)
                lineTo(353f, 602f)
                lineTo(751f, 205f)
                quadTo(765f, 191f, 782.5f, 191.5f)
                quadTo(800f, 192f, 814f, 205f)
                lineTo(916f, 306f)
                quadTo(930f, 320f, 930f, 338f)
                quadTo(930f, 356f, 916f, 370f)
                lineTo(518f, 767f)
                close()
                moveTo(359f, 800f)
                quadTo(342f, 804f, 329f, 791f)
                quadTo(316f, 778f, 320f, 761f)
                lineTo(353f, 602f)
                lineTo(518f, 767f)
                lineTo(359f, 800f)
                close()
            }
        }.build()
        return _StylusNote!!
    }

@Suppress("ObjectPropertyName")
private var _StylusNote: ImageVector? = null
