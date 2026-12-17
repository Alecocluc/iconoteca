package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Grass: ImageVector
    get() {
        if (_Grass != null) {
            return _Grass!!
        }
        _Grass = ImageVector.Builder(
            name = "Grass",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(110f, 800f)
                quadTo(97f, 800f, 88.5f, 791.5f)
                quadTo(80f, 783f, 80f, 770f)
                quadTo(80f, 757f, 88.5f, 748.5f)
                quadTo(97f, 740f, 110f, 740f)
                lineTo(320f, 740f)
                quadTo(304f, 668f, 258f, 610.5f)
                quadTo(212f, 553f, 151f, 519f)
                quadTo(128f, 506f, 131f, 493f)
                quadTo(134f, 480f, 160f, 480f)
                quadTo(294f, 480f, 387f, 573f)
                quadTo(480f, 666f, 480f, 800f)
                lineTo(110f, 800f)
                close()
                moveTo(540f, 800f)
                quadTo(540f, 758f, 532f, 726.5f)
                quadTo(524f, 695f, 512f, 664f)
                quadTo(552f, 576f, 632f, 528f)
                quadTo(712f, 480f, 800f, 480f)
                quadTo(826f, 480f, 829f, 493f)
                quadTo(832f, 506f, 809f, 519f)
                quadTo(746f, 554f, 700f, 612.5f)
                quadTo(654f, 671f, 640f, 740f)
                lineTo(850f, 740f)
                quadTo(863f, 740f, 871.5f, 748.5f)
                quadTo(880f, 757f, 880f, 770f)
                quadTo(880f, 783f, 871.5f, 791.5f)
                quadTo(863f, 800f, 850f, 800f)
                lineTo(540f, 800f)
                close()
                moveTo(482f, 607f)
                quadTo(468f, 479f, 533.5f, 383.5f)
                quadTo(599f, 288f, 704f, 255f)
                quadTo(729f, 247f, 737.5f, 259f)
                quadTo(746f, 271f, 728f, 288f)
                quadTo(690f, 324f, 660.5f, 370f)
                quadTo(631f, 416f, 621f, 466f)
                quadTo(577f, 487f, 541f, 524.5f)
                quadTo(505f, 562f, 482f, 607f)
                close()
                moveTo(421f, 531f)
                quadTo(405f, 516f, 386f, 501f)
                quadTo(367f, 486f, 354f, 478f)
                quadTo(357f, 466f, 358.5f, 451.5f)
                quadTo(360f, 437f, 360f, 428f)
                quadTo(360f, 373f, 347f, 322f)
                quadTo(334f, 271f, 310f, 225f)
                quadTo(297f, 202f, 309f, 194f)
                quadTo(321f, 186f, 342f, 202f)
                quadTo(387f, 236f, 419.5f, 283f)
                quadTo(452f, 330f, 468f, 387f)
                quadTo(450f, 419f, 437.5f, 456.5f)
                quadTo(425f, 494f, 421f, 531f)
                close()
            }
        }.build()
        return _Grass!!
    }

@Suppress("ObjectPropertyName")
private var _Grass: ImageVector? = null
