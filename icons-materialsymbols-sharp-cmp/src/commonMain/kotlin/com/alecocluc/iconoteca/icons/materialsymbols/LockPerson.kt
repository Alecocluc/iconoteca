package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.LockPerson: ImageVector
    get() {
        if (_LockPerson != null) {
            return _LockPerson!!
        }
        _LockPerson = ImageVector.Builder(
            name = "LockPerson",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(800.5f, 691.5f)
                quadTo(820f, 672f, 820f, 644f)
                quadTo(820f, 616f, 800.5f, 597f)
                quadTo(781f, 578f, 753f, 578f)
                quadTo(726f, 578f, 706.5f, 597.5f)
                quadTo(687f, 617f, 687f, 644f)
                quadTo(687f, 672f, 706f, 691.5f)
                quadTo(725f, 711f, 753f, 711f)
                quadTo(781f, 711f, 800.5f, 691.5f)
                close()
                moveTo(815f, 828.5f)
                quadTo(844f, 813f, 862f, 786f)
                quadTo(836f, 772f, 809f, 763.5f)
                quadTo(782f, 755f, 753f, 755f)
                quadTo(724f, 755f, 697f, 763.5f)
                quadTo(670f, 772f, 644f, 786f)
                quadTo(662f, 813f, 691f, 828.5f)
                quadTo(720f, 844f, 753f, 844f)
                quadTo(786f, 844f, 815f, 828.5f)
                close()
                moveTo(350f, 326f)
                lineTo(610f, 326f)
                lineTo(610f, 233f)
                quadTo(610f, 176f, 572.5f, 138f)
                quadTo(535f, 100f, 480f, 100f)
                quadTo(425f, 100f, 387.5f, 138f)
                quadTo(350f, 176f, 350f, 233f)
                lineTo(350f, 326f)
                close()
                moveTo(557f, 880f)
                lineTo(160f, 880f)
                lineTo(160f, 326f)
                lineTo(290f, 326f)
                lineTo(290f, 233f)
                quadTo(290f, 152f, 345f, 96f)
                quadTo(400f, 40f, 480f, 40f)
                quadTo(560f, 40f, 615f, 96f)
                quadTo(670f, 152f, 670f, 233f)
                lineTo(670f, 326f)
                lineTo(800f, 326f)
                lineTo(800f, 473f)
                quadTo(787f, 470f, 773f, 469f)
                quadTo(759f, 468f, 740f, 468f)
                lineTo(740f, 386f)
                lineTo(220f, 386f)
                lineTo(220f, 820f)
                lineTo(521f, 820f)
                quadTo(528f, 837f, 536f, 850.5f)
                quadTo(544f, 864f, 557f, 880f)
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
                moveTo(220f, 386f)
                lineTo(220f, 820f)
                lineTo(220f, 386f)
                close()
            }
        }.build()
        return _LockPerson!!
    }

@Suppress("ObjectPropertyName")
private var _LockPerson: ImageVector? = null
