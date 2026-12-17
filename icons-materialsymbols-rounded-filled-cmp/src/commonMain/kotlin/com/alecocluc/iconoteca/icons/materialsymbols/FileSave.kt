package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FileSave: ImageVector
    get() {
        if (_FileSave != null) {
            return _FileSave!!
        }
        _FileSave = ImageVector.Builder(
            name = "FileSave",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(709f, 815f)
                lineTo(605f, 711f)
                quadTo(596f, 702f, 596f, 690f)
                quadTo(596f, 678f, 605f, 669f)
                quadTo(614f, 660f, 626f, 660f)
                quadTo(638f, 660f, 647f, 669f)
                lineTo(700f, 722f)
                lineTo(700f, 571f)
                quadTo(700f, 558f, 708.5f, 549.5f)
                quadTo(717f, 541f, 730f, 541f)
                quadTo(743f, 541f, 751.5f, 549.5f)
                quadTo(760f, 558f, 760f, 571f)
                lineTo(760f, 722f)
                lineTo(813f, 669f)
                quadTo(822f, 660f, 834f, 660f)
                quadTo(846f, 660f, 855f, 669f)
                quadTo(864f, 678f, 864f, 690f)
                quadTo(864f, 702f, 855f, 711f)
                lineTo(751f, 815f)
                quadTo(742f, 824f, 730f, 824f)
                quadTo(718f, 824f, 709f, 815f)
                close()
                moveTo(610f, 960f)
                quadTo(597f, 960f, 588.5f, 951.5f)
                quadTo(580f, 943f, 580f, 930f)
                quadTo(580f, 917f, 588.5f, 908.5f)
                quadTo(597f, 900f, 610f, 900f)
                lineTo(850f, 900f)
                quadTo(863f, 900f, 871.5f, 908.5f)
                quadTo(880f, 917f, 880f, 930f)
                quadTo(880f, 943f, 871.5f, 951.5f)
                quadTo(863f, 960f, 850f, 960f)
                lineTo(610f, 960f)
                close()
                moveTo(220f, 800f)
                quadTo(196f, 800f, 178f, 782f)
                quadTo(160f, 764f, 160f, 740f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(501f, 80f)
                quadTo(513f, 80f, 524.5f, 85f)
                quadTo(536f, 90f, 544f, 98f)
                lineTo(742f, 296f)
                quadTo(750f, 304f, 755f, 315.5f)
                quadTo(760f, 327f, 760f, 339f)
                lineTo(760f, 451f)
                quadTo(760f, 464f, 751.5f, 472.5f)
                quadTo(743f, 481f, 730f, 481f)
                lineTo(580f, 481f)
                quadTo(555f, 481f, 537.5f, 498.5f)
                quadTo(520f, 516f, 520f, 541f)
                lineTo(520f, 770f)
                quadTo(520f, 783f, 511.5f, 791.5f)
                quadTo(503f, 800f, 490f, 800f)
                lineTo(220f, 800f)
                close()
                moveTo(545f, 340f)
                lineTo(700f, 340f)
                lineTo(500f, 140f)
                lineTo(700f, 340f)
                lineTo(500f, 140f)
                lineTo(500f, 295f)
                quadTo(500f, 314f, 513f, 327f)
                quadTo(526f, 340f, 545f, 340f)
                close()
            }
        }.build()
        return _FileSave!!
    }

@Suppress("ObjectPropertyName")
private var _FileSave: ImageVector? = null
