package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.LockClock: ImageVector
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
                quadTo(610f, 176f, 572.5f, 138f)
                quadTo(535f, 100f, 480f, 100f)
                quadTo(425f, 100f, 387.5f, 138f)
                quadTo(350f, 176f, 350f, 233f)
                lineTo(350f, 326f)
                close()
                moveTo(220f, 880f)
                quadTo(197f, 880f, 178.5f, 861.5f)
                quadTo(160f, 843f, 160f, 820f)
                lineTo(160f, 386f)
                quadTo(160f, 363f, 178.5f, 344.5f)
                quadTo(197f, 326f, 220f, 326f)
                lineTo(290f, 326f)
                lineTo(290f, 233f)
                quadTo(290f, 152f, 345f, 96f)
                quadTo(400f, 40f, 480f, 40f)
                quadTo(560f, 40f, 615f, 96f)
                quadTo(670f, 152f, 670f, 233f)
                lineTo(670f, 326f)
                lineTo(740f, 326f)
                quadTo(763f, 326f, 781.5f, 344.5f)
                quadTo(800f, 363f, 800f, 386f)
                lineTo(800f, 435f)
                quadTo(800f, 449.5f, 790.68f, 456.75f)
                quadTo(781.36f, 464f, 770.18f, 464f)
                quadTo(759f, 464f, 749.5f, 456.5f)
                quadTo(740f, 449f, 740f, 434f)
                lineTo(740f, 386f)
                lineTo(220f, 386f)
                lineTo(220f, 820f)
                lineTo(518f, 820f)
                quadTo(530.75f, 820f, 539.38f, 828.68f)
                quadTo(548f, 837.35f, 548f, 850.18f)
                quadTo(548f, 863f, 539.38f, 871.5f)
                quadTo(530.75f, 880f, 518f, 880f)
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
                lineTo(770f, 615.96f)
                quadTo(770f, 607f, 764f, 601f)
                quadTo(758f, 595f, 749f, 595f)
                quadTo(740f, 595f, 734f, 601f)
                quadTo(728f, 607f, 728f, 615.97f)
                lineTo(728f, 718f)
                quadTo(728f, 724.07f, 730.5f, 729.76f)
                quadTo(733f, 735.45f, 738f, 740f)
                lineTo(814f, 810f)
                quadTo(819f, 815f, 827f, 814.5f)
                quadTo(835f, 814f, 840f, 809f)
                quadTo(846f, 803f, 845.5f, 795f)
                quadTo(845f, 787f, 839f, 782f)
                lineTo(770f, 719f)
                close()
                moveTo(220f, 386f)
                lineTo(220f, 820f)
                lineTo(220f, 386f)
                close()
            }
        }.build()
        return _LockClock!!
    }

@Suppress("ObjectPropertyName")
private var _LockClock: ImageVector? = null
