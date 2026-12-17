package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MaskedTransitions: ImageVector
    get() {
        if (_MaskedTransitions != null) {
            return _MaskedTransitions!!
        }
        _MaskedTransitions = ImageVector.Builder(
            name = "MaskedTransitions",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(162.5f, 797.5f)
                quadTo(80f, 715f, 80f, 600f)
                quadTo(80f, 485f, 162.5f, 402.5f)
                quadTo(245f, 320f, 360f, 320f)
                quadTo(475f, 320f, 557.5f, 402.5f)
                quadTo(640f, 485f, 640f, 600f)
                quadTo(640f, 715f, 557.5f, 797.5f)
                quadTo(475f, 880f, 360f, 880f)
                quadTo(245f, 880f, 162.5f, 797.5f)
                close()
                moveTo(515.5f, 755.5f)
                quadTo(580f, 691f, 580f, 600f)
                quadTo(580f, 509f, 515.5f, 444.5f)
                quadTo(451f, 380f, 360f, 380f)
                quadTo(269f, 380f, 204.5f, 444.5f)
                quadTo(140f, 509f, 140f, 600f)
                quadTo(140f, 691f, 204.5f, 755.5f)
                quadTo(269f, 820f, 360f, 820f)
                quadTo(451f, 820f, 515.5f, 755.5f)
                close()
                moveTo(668f, 632f)
                quadTo(669f, 625f, 669.5f, 616.5f)
                quadTo(670f, 608f, 670f, 600f)
                quadTo(670f, 473f, 578.5f, 381.5f)
                quadTo(487f, 290f, 360f, 290f)
                quadTo(352f, 290f, 344f, 290.5f)
                quadTo(336f, 291f, 329f, 292f)
                quadTo(351f, 202f, 427f, 141f)
                quadTo(503f, 80f, 600f, 80f)
                quadTo(715f, 80f, 797.5f, 162.5f)
                quadTo(880f, 245f, 880f, 360f)
                quadTo(880f, 457f, 819.5f, 532.5f)
                quadTo(759f, 608f, 668f, 632f)
                close()
            }
        }.build()
        return _MaskedTransitions!!
    }

@Suppress("ObjectPropertyName")
private var _MaskedTransitions: ImageVector? = null
