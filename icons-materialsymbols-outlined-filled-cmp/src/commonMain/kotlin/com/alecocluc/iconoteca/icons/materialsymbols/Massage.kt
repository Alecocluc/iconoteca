package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Massage: ImageVector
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
                lineTo(928f, 512f)
                quadTo(898f, 541f, 855.5f, 530f)
                quadTo(813f, 519f, 773f, 498f)
                lineTo(529f, 369f)
                lineTo(425f, 361f)
                lineTo(420f, 421f)
                lineTo(512f, 427f)
                lineTo(629f, 489f)
                quadTo(643f, 497f, 646.5f, 511.5f)
                quadTo(650f, 526f, 644f, 540f)
                quadTo(638f, 554f, 622.5f, 563.5f)
                quadTo(607f, 573f, 584f, 571f)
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
