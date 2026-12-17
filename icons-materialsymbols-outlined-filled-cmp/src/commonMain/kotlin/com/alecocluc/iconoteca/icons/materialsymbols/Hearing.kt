package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Hearing: ImageVector
    get() {
        if (_Hearing != null) {
            return _Hearing!!
        }
        _Hearing = ImageVector.Builder(
            name = "Hearing",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(272f, 879f)
                quadTo(329f, 879f, 371f, 848f)
                quadTo(413f, 817f, 433f, 766f)
                quadTo(453f, 715f, 472.5f, 686.5f)
                quadTo(492f, 658f, 546f, 615f)
                quadTo(612f, 562f, 641f, 502f)
                quadTo(670f, 442f, 670f, 356f)
                quadTo(670f, 236f, 594f, 159.5f)
                quadTo(518f, 83f, 398f, 83f)
                quadTo(280f, 83f, 202.5f, 156.5f)
                quadTo(125f, 230f, 120f, 344f)
                lineTo(180f, 344f)
                quadTo(185f, 256f, 245.5f, 199.5f)
                quadTo(306f, 143f, 398f, 143f)
                quadTo(488f, 143f, 549f, 204.5f)
                quadTo(610f, 266f, 610f, 356f)
                quadTo(610f, 428f, 582f, 480.5f)
                quadTo(554f, 533f, 489f, 582f)
                quadTo(450f, 611f, 426.5f, 645f)
                quadTo(403f, 679f, 382f, 729f)
                quadTo(365f, 771f, 337.5f, 795f)
                quadTo(310f, 819f, 272f, 819f)
                quadTo(237f, 819f, 211.5f, 795f)
                quadTo(186f, 771f, 181f, 736f)
                lineTo(121f, 736f)
                quadTo(126f, 796f, 169f, 837.5f)
                quadTo(212f, 879f, 272f, 879f)
                close()
                moveTo(721f, 658f)
                quadTo(778f, 595f, 809f, 516.5f)
                quadTo(840f, 438f, 840f, 352f)
                quadTo(840f, 267f, 810.5f, 187.5f)
                quadTo(781f, 108f, 721f, 47f)
                lineTo(676f, 87f)
                quadTo(728f, 140f, 754f, 208.5f)
                quadTo(780f, 277f, 780f, 352f)
                quadTo(780f, 426f, 753.5f, 494.5f)
                quadTo(727f, 563f, 676f, 617f)
                lineTo(721f, 658f)
                close()
                moveTo(464f, 422f)
                quadTo(491f, 395f, 491f, 356f)
                quadTo(491f, 317f, 464f, 289f)
                quadTo(437f, 261f, 398f, 261f)
                quadTo(359f, 261f, 331f, 289f)
                quadTo(303f, 317f, 303f, 356f)
                quadTo(303f, 395f, 331f, 422f)
                quadTo(359f, 449f, 398f, 449f)
                quadTo(437f, 449f, 464f, 422f)
                close()
            }
        }.build()
        return _Hearing!!
    }

@Suppress("ObjectPropertyName")
private var _Hearing: ImageVector? = null
