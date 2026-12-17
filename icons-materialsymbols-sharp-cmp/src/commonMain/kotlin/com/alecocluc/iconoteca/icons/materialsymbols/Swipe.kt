package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Swipe: ImageVector
    get() {
        if (_Swipe != null) {
            return _Swipe!!
        }
        _Swipe = ImageVector.Builder(
            name = "Swipe",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(880f, 260f)
                lineTo(700f, 260f)
                lineTo(700f, 220f)
                lineTo(833f, 220f)
                quadTo(758f, 155f, 668.5f, 117.5f)
                quadTo(579f, 80f, 480f, 80f)
                quadTo(381f, 80f, 291.5f, 117.5f)
                quadTo(202f, 155f, 127f, 220f)
                lineTo(260f, 220f)
                lineTo(260f, 260f)
                lineTo(80f, 260f)
                lineTo(80f, 80f)
                lineTo(120f, 80f)
                lineTo(120f, 173f)
                quadTo(198f, 111f, 289f, 75.5f)
                quadTo(380f, 40f, 480f, 40f)
                quadTo(580f, 40f, 671f, 75.5f)
                quadTo(762f, 111f, 840f, 173f)
                lineTo(840f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 260f)
                close()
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
                lineTo(487f, 390f)
                lineTo(547f, 390f)
                lineTo(547f, 590f)
                lineTo(487f, 590f)
                close()
                moveTo(613f, 590f)
                lineTo(613f, 430f)
                lineTo(673f, 430f)
                lineTo(673f, 590f)
                lineTo(613f, 590f)
                close()
                moveTo(578f, 695f)
                close()
            }
        }.build()
        return _Swipe!!
    }

@Suppress("ObjectPropertyName")
private var _Swipe: ImageVector? = null
