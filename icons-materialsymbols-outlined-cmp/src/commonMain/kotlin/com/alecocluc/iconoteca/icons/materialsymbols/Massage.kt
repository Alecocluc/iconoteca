package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Massage: ImageVector
    get() {
        if (_Massage != null) {
            return _Massage!!
        }
        _Massage = ImageVector.Builder(
            name = "Massage",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(326f, 483f)
                lineTo(565f, 508f)
                lineTo(590f, 456f)
                lineTo(512f, 414f)
                lineTo(420f, 408f)
                lineTo(425f, 348f)
                lineTo(529f, 356f)
                lineTo(768f, 482f)
                quadTo(793f, 495f, 820.5f, 494.5f)
                quadTo(848f, 494f, 871f, 477f)
                lineTo(642f, 261f)
                lineTo(372f, 261f)
                lineTo(299f, 157f)
                lineTo(156f, 224f)
                lineTo(243f, 425f)
                quadTo(254f, 451f, 276.5f, 466f)
                quadTo(299f, 481f, 326f, 483f)
                close()
                moveTo(319f, 543f)
                quadTo(275f, 538f, 240f, 513f)
                quadTo(205f, 488f, 188f, 448f)
                lineTo(80f, 195f)
                lineTo(319f, 79f)
                lineTo(404f, 201f)
                lineTo(645f, 201f)
                quadTo(656f, 201f, 667f, 205.5f)
                quadTo(678f, 210f, 686f, 218f)
                lineTo(960f, 480f)
                lineTo(932f, 508f)
                quadTo(893f, 546f, 840.5f, 553f)
                quadTo(788f, 560f, 740f, 534f)
                lineTo(644f, 484f)
                lineTo(619f, 535f)
                quadTo(610f, 552f, 593.5f, 561.5f)
                quadTo(577f, 571f, 558f, 569f)
                lineTo(319f, 543f)
                close()
                moveTo(127f, 840f)
                lineTo(110f, 782f)
                lineTo(314f, 731f)
                quadTo(392f, 711f, 469.5f, 695.5f)
                quadTo(547f, 680f, 628f, 680f)
                quadTo(703f, 680f, 771.5f, 708.5f)
                quadTo(840f, 737f, 897f, 787f)
                lineTo(856f, 831f)
                quadTo(809f, 787f, 750.5f, 763.5f)
                quadTo(692f, 740f, 629f, 740f)
                quadTo(549f, 740f, 472.5f, 756f)
                quadTo(396f, 772f, 319f, 791f)
                lineTo(127f, 840f)
                close()
            }
        }.build()
        return _Massage!!
    }

@Suppress("ObjectPropertyName")
private var _Massage: ImageVector? = null
