package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.LockClock: ImageVector
    get() {
        if (_LockClock != null) {
            return _LockClock!!
        }
        _LockClock = ImageVector.Builder(
            name = "LockClock",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(350f, 326f)
                lineTo(610f, 326f)
                lineTo(610f, 233f)
                quadTo(610f, 178f, 572f, 139f)
                quadTo(534f, 100f, 480f, 100f)
                quadTo(426f, 100f, 388f, 139f)
                quadTo(350f, 178f, 350f, 233f)
                lineTo(350f, 326f)
                close()
                moveTo(220f, 880f)
                quadTo(195f, 880f, 177.5f, 862.5f)
                quadTo(160f, 845f, 160f, 820f)
                lineTo(160f, 386f)
                quadTo(160f, 361f, 177.5f, 343.5f)
                quadTo(195f, 326f, 220f, 326f)
                lineTo(290f, 326f)
                lineTo(290f, 233f)
                quadTo(290f, 153f, 345.5f, 96.5f)
                quadTo(401f, 40f, 480f, 40f)
                quadTo(559f, 40f, 614.5f, 96.5f)
                quadTo(670f, 153f, 670f, 233f)
                lineTo(670f, 326f)
                lineTo(740f, 326f)
                quadTo(765f, 326f, 782.5f, 343.5f)
                quadTo(800f, 361f, 800f, 386f)
                lineTo(800f, 440f)
                quadTo(800f, 453f, 790.5f, 461.5f)
                quadTo(781f, 470f, 768f, 468f)
                quadTo(761f, 467f, 754f, 467.5f)
                quadTo(747f, 468f, 740f, 468f)
                quadTo(638f, 472f, 569f, 545.5f)
                quadTo(500f, 619f, 500f, 721f)
                quadTo(500f, 754f, 508.5f, 785f)
                quadTo(517f, 816f, 533f, 844f)
                quadTo(540f, 856f, 533.5f, 868f)
                quadTo(527f, 880f, 514f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(617f, 857f)
                quadTo(560f, 800f, 560f, 721f)
                quadTo(560f, 642f, 617f, 585f)
                quadTo(674f, 528f, 753f, 528f)
                quadTo(832f, 528f, 889f, 585f)
                quadTo(946f, 642f, 946f, 721f)
                quadTo(946f, 800f, 889f, 857f)
                quadTo(832f, 914f, 753f, 914f)
                quadTo(674f, 914f, 617f, 857f)
                close()
                moveTo(770f, 719f)
                lineTo(770f, 616f)
                quadTo(770f, 607f, 764f, 601f)
                quadTo(758f, 595f, 749f, 595f)
                quadTo(740f, 595f, 734f, 601f)
                quadTo(728f, 607f, 728f, 616f)
                lineTo(728f, 718f)
                quadTo(728f, 724f, 730.5f, 729.5f)
                quadTo(733f, 735f, 738f, 740f)
                lineTo(814f, 810f)
                quadTo(819f, 815f, 827f, 814.5f)
                quadTo(835f, 814f, 840f, 809f)
                quadTo(846f, 803f, 845.5f, 795f)
                quadTo(845f, 787f, 839f, 782f)
                lineTo(770f, 719f)
                close()
            }
        }.build()
        return _LockClock!!
    }

@Suppress("ObjectPropertyName")
private var _LockClock: ImageVector? = null
