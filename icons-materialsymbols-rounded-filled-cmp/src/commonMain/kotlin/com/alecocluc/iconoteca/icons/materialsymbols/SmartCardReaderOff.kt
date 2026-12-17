package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SmartCardReaderOff: ImageVector
    get() {
        if (_SmartCardReaderOff != null) {
            return _SmartCardReaderOff!!
        }
        _SmartCardReaderOff = ImageVector.Builder(
            name = "SmartCardReaderOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(345f, 501f)
                quadTo(370f, 501f, 387f, 486f)
                quadTo(404f, 471f, 415f, 451f)
                lineTo(323f, 359f)
                lineTo(323f, 479f)
                quadTo(323f, 488f, 329.5f, 494.5f)
                quadTo(336f, 501f, 345f, 501f)
                close()
                moveTo(110f, 830f)
                quadTo(97f, 830f, 88.5f, 821.5f)
                quadTo(80f, 813f, 80f, 800f)
                lineTo(80f, 710f)
                quadTo(80f, 685f, 97.5f, 667.5f)
                quadTo(115f, 650f, 140f, 650f)
                lineTo(614f, 650f)
                lineTo(534f, 570f)
                lineTo(233f, 570f)
                quadTo(220f, 570f, 211.5f, 561.5f)
                quadTo(203f, 553f, 203f, 540f)
                lineTo(203f, 239f)
                lineTo(47f, 83f)
                quadTo(38f, 74f, 38.5f, 61.5f)
                quadTo(39f, 49f, 48f, 40f)
                quadTo(57f, 31f, 69.5f, 31f)
                quadTo(82f, 31f, 91f, 40f)
                lineTo(856f, 805f)
                quadTo(865f, 814f, 864.5f, 826.5f)
                quadTo(864f, 839f, 855f, 848f)
                quadTo(846f, 857f, 833.5f, 856.5f)
                quadTo(821f, 856f, 812f, 847f)
                lineTo(795f, 830f)
                lineTo(110f, 830f)
                close()
                moveTo(706f, 571f)
                lineTo(554f, 419f)
                quadTo(583f, 419f, 604f, 398f)
                quadTo(625f, 377f, 625f, 348f)
                quadTo(625f, 319f, 604f, 298f)
                quadTo(583f, 277f, 554f, 277f)
                quadTo(525f, 277f, 504f, 298f)
                quadTo(483f, 319f, 483f, 348f)
                lineTo(216f, 81f)
                quadTo(202f, 67f, 209.5f, 48.5f)
                quadTo(217f, 30f, 237f, 30f)
                lineTo(697f, 30f)
                quadTo(721f, 30f, 739f, 48f)
                quadTo(757f, 66f, 757f, 90f)
                lineTo(757f, 550f)
                quadTo(757f, 570f, 738.5f, 577.5f)
                quadTo(720f, 585f, 706f, 571f)
                close()
            }
        }.build()
        return _SmartCardReaderOff!!
    }

@Suppress("ObjectPropertyName")
private var _SmartCardReaderOff: ImageVector? = null
