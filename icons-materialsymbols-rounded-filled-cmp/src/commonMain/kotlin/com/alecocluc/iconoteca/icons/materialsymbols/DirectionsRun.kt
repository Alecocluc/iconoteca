package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.DirectionsRun: ImageVector
    get() {
        if (_DirectionsRun != null) {
            return _DirectionsRun!!
        }
        _DirectionsRun = ImageVector.Builder(
            name = "DirectionsRun",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(535f, 890f)
                lineTo(535f, 681f)
                lineTo(427f, 582f)
                lineTo(391f, 741f)
                quadTo(388f, 753f, 378f, 759.5f)
                quadTo(368f, 766f, 356f, 764f)
                lineTo(148f, 721f)
                quadTo(137f, 719f, 130f, 709f)
                quadTo(123f, 699f, 125f, 687f)
                quadTo(127f, 675f, 137.5f, 669f)
                quadTo(148f, 663f, 159f, 665f)
                lineTo(330f, 699f)
                lineTo(403f, 330f)
                lineTo(303f, 377f)
                lineTo(303f, 481f)
                quadTo(303f, 494f, 294.5f, 502.5f)
                quadTo(286f, 511f, 273f, 511f)
                quadTo(260f, 511f, 251.5f, 502.5f)
                quadTo(243f, 494f, 243f, 481f)
                lineTo(243f, 356f)
                quadTo(243f, 347f, 248f, 339.5f)
                quadTo(253f, 332f, 261f, 328f)
                lineTo(407f, 267f)
                quadTo(439f, 253f, 452.5f, 249.5f)
                quadTo(466f, 246f, 480f, 246f)
                quadTo(500f, 246f, 515.5f, 254.5f)
                quadTo(531f, 263f, 542f, 280f)
                lineTo(584f, 347f)
                quadTo(607f, 384f, 644f, 412.5f)
                quadTo(681f, 441f, 730f, 449f)
                quadTo(743f, 451f, 751.5f, 459.5f)
                quadTo(760f, 468f, 760f, 481f)
                quadTo(760f, 493f, 751.5f, 502f)
                quadTo(743f, 511f, 731f, 509f)
                quadTo(674f, 503f, 628.5f, 472.5f)
                quadTo(583f, 442f, 543f, 387f)
                lineTo(504f, 545f)
                lineTo(585f, 620f)
                quadTo(590f, 625f, 592.5f, 630.5f)
                quadTo(595f, 636f, 595f, 642f)
                lineTo(595f, 890f)
                quadTo(595f, 903f, 586.5f, 911.5f)
                quadTo(578f, 920f, 565f, 920f)
                quadTo(552f, 920f, 543.5f, 911.5f)
                quadTo(535f, 903f, 535f, 890f)
                close()
                moveTo(488.5f, 184.5f)
                quadTo(467f, 163f, 467f, 133f)
                quadTo(467f, 103f, 488.5f, 81.5f)
                quadTo(510f, 60f, 540f, 60f)
                quadTo(570f, 60f, 591.5f, 81.5f)
                quadTo(613f, 103f, 613f, 133f)
                quadTo(613f, 163f, 591.5f, 184.5f)
                quadTo(570f, 206f, 540f, 206f)
                quadTo(510f, 206f, 488.5f, 184.5f)
                close()
            }
        }.build()
        return _DirectionsRun!!
    }

@Suppress("ObjectPropertyName")
private var _DirectionsRun: ImageVector? = null
