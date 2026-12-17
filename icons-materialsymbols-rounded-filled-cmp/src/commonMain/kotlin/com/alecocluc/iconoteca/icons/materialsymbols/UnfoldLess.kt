package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.UnfoldLess: ImageVector
    get() {
        if (_UnfoldLess != null) {
            return _UnfoldLess!!
        }
        _UnfoldLess = ImageVector.Builder(
            name = "UnfoldLess",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 663f)
                lineTo(364f, 779f)
                quadTo(355f, 788f, 343f, 787.5f)
                quadTo(331f, 787f, 322f, 778f)
                quadTo(313f, 769f, 313f, 756.5f)
                quadTo(313f, 744f, 322f, 735f)
                lineTo(459f, 598f)
                quadTo(464f, 593f, 469f, 591f)
                quadTo(474f, 589f, 480f, 589f)
                quadTo(486f, 589f, 491f, 591f)
                quadTo(496f, 593f, 501f, 598f)
                lineTo(639f, 736f)
                quadTo(648f, 745f, 648f, 757f)
                quadTo(648f, 769f, 639f, 778f)
                quadTo(630f, 787f, 617.5f, 787f)
                quadTo(605f, 787f, 596f, 778f)
                lineTo(480f, 663f)
                close()
                moveTo(480f, 297f)
                lineTo(596f, 181f)
                quadTo(605f, 172f, 617f, 172.5f)
                quadTo(629f, 173f, 638f, 182f)
                quadTo(647f, 191f, 647f, 203.5f)
                quadTo(647f, 216f, 638f, 225f)
                lineTo(501f, 362f)
                quadTo(496f, 367f, 491f, 369f)
                quadTo(486f, 371f, 480f, 371f)
                quadTo(474f, 371f, 469f, 369f)
                quadTo(464f, 367f, 459f, 362f)
                lineTo(321f, 224f)
                quadTo(312f, 215f, 312.5f, 202.5f)
                quadTo(313f, 190f, 322f, 181f)
                quadTo(331f, 172f, 343.5f, 172f)
                quadTo(356f, 172f, 365f, 181f)
                lineTo(480f, 297f)
                close()
            }
        }.build()
        return _UnfoldLess!!
    }

@Suppress("ObjectPropertyName")
private var _UnfoldLess: ImageVector? = null
