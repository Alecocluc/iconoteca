package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.StylusNote: ImageVector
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
                moveTo(219f, 749f)
                quadTo(131f, 743f, 85.5f, 708.5f)
                quadTo(40f, 674f, 40f, 611f)
                quadTo(40f, 551f, 91f, 513f)
                quadTo(142f, 475f, 233f, 467f)
                quadTo(277f, 463f, 298.5f, 451f)
                quadTo(320f, 439f, 320f, 418f)
                quadTo(320f, 389f, 291f, 373.5f)
                quadTo(262f, 358f, 194f, 351f)
                lineTo(199f, 291f)
                quadTo(288f, 300f, 334f, 332f)
                quadTo(380f, 364f, 380f, 418f)
                quadTo(380f, 464f, 342.5f, 493f)
                quadTo(305f, 522f, 238f, 527f)
                quadTo(169f, 532f, 134.5f, 553f)
                quadTo(100f, 574f, 100f, 611f)
                quadTo(100f, 646f, 130.5f, 665.5f)
                quadTo(161f, 685f, 222f, 689f)
                lineTo(219f, 749f)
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
