package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.SwipeRight2: ImageVector
    get() {
        if (_SwipeRight2 != null) {
            return _SwipeRight2!!
        }
        _SwipeRight2 = ImageVector.Builder(
            name = "SwipeRight2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(424f, 880f)
                lineTo(184f, 640f)
                lineTo(223f, 583f)
                lineTo(360f, 620f)
                lineTo(360f, 250f)
                lineTo(420f, 250f)
                lineTo(420f, 700f)
                lineTo(296f, 667f)
                lineTo(449f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 510f)
                lineTo(800f, 510f)
                lineTo(800f, 880f)
                lineTo(424f, 880f)
                close()
                moveTo(487f, 590f)
                lineTo(487f, 160f)
                lineTo(547f, 160f)
                lineTo(547f, 590f)
                lineTo(487f, 590f)
                close()
                moveTo(613f, 590f)
                lineTo(613f, 430f)
                lineTo(673f, 430f)
                lineTo(673f, 590f)
                lineTo(613f, 590f)
                close()
                moveTo(80f, 260f)
                quadTo(129f, 155f, 232.5f, 97.5f)
                quadTo(336f, 40f, 470f, 40f)
                quadTo(573f, 40f, 666f, 74.5f)
                quadTo(759f, 109f, 840f, 173f)
                lineTo(840f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 260f)
                lineTo(700f, 260f)
                lineTo(700f, 220f)
                lineTo(833f, 220f)
                quadTo(754f, 151f, 661.98f, 115.5f)
                quadTo(569.97f, 80f, 470f, 80f)
                quadTo(355f, 80f, 265.5f, 126f)
                quadTo(176f, 172f, 125f, 260f)
                lineTo(80f, 260f)
                close()
                moveTo(578f, 695f)
                close()
            }
        }.build()
        return _SwipeRight2!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeRight2: ImageVector? = null
