package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PowerOff: ImageVector
    get() {
        if (_PowerOff != null) {
            return _PowerOff!!
        }
        _PowerOff = ImageVector.Builder(
            name = "PowerOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(412f, 840f)
                quadTo(399f, 840f, 390.5f, 831.5f)
                quadTo(382f, 823f, 382f, 810f)
                lineTo(382f, 722f)
                lineTo(256f, 583f)
                quadTo(248f, 575f, 244f, 564.5f)
                quadTo(240f, 554f, 240f, 543f)
                lineTo(240f, 351f)
                quadTo(240f, 326f, 257f, 308.5f)
                quadTo(274f, 291f, 298f, 291f)
                lineTo(298f, 375f)
                lineTo(88f, 165f)
                quadTo(79f, 156f, 79f, 144f)
                quadTo(79f, 132f, 88f, 123f)
                quadTo(97f, 114f, 109f, 114f)
                quadTo(121f, 114f, 130f, 123f)
                lineTo(838f, 831f)
                quadTo(847f, 840f, 847f, 852f)
                quadTo(847f, 864f, 838f, 873f)
                quadTo(829f, 882f, 817f, 882f)
                quadTo(805f, 882f, 796f, 873f)
                lineTo(610f, 687f)
                lineTo(578f, 722f)
                lineTo(578f, 810f)
                quadTo(578f, 823f, 569.5f, 831.5f)
                quadTo(561f, 840f, 548f, 840f)
                lineTo(412f, 840f)
                close()
                moveTo(692f, 600f)
                lineTo(342f, 250f)
                lineTo(342f, 150f)
                quadTo(342f, 137f, 350.5f, 128.5f)
                quadTo(359f, 120f, 372f, 120f)
                quadTo(385f, 120f, 393.5f, 128.5f)
                quadTo(402f, 137f, 402f, 150f)
                lineTo(402f, 291f)
                lineTo(558f, 291f)
                lineTo(558f, 150f)
                quadTo(558f, 137f, 566.5f, 128.5f)
                quadTo(575f, 120f, 588f, 120f)
                quadTo(601f, 120f, 609.5f, 128.5f)
                quadTo(618f, 137f, 618f, 150f)
                lineTo(618f, 321f)
                lineTo(588f, 291f)
                lineTo(660f, 291f)
                quadTo(685f, 291f, 702.5f, 308.5f)
                quadTo(720f, 326f, 720f, 351f)
                lineTo(720f, 545f)
                quadTo(720f, 556f, 716.5f, 566.5f)
                quadTo(713f, 577f, 705f, 585f)
                lineTo(692f, 600f)
                close()
            }
        }.build()
        return _PowerOff!!
    }

@Suppress("ObjectPropertyName")
private var _PowerOff: ImageVector? = null
