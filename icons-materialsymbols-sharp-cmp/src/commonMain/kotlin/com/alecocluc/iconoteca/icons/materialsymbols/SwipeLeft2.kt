package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.SwipeLeft2: ImageVector
    get() {
        if (_SwipeLeft2 != null) {
            return _SwipeLeft2!!
        }
        _SwipeLeft2 = ImageVector.Builder(
            name = "SwipeLeft2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 260f)
                lineTo(80f, 80f)
                lineTo(120f, 80f)
                lineTo(120f, 173f)
                quadTo(201f, 109f, 294f, 74.5f)
                quadTo(387f, 40f, 490f, 40f)
                quadTo(624f, 40f, 727.5f, 97.5f)
                quadTo(831f, 155f, 880f, 260f)
                lineTo(835f, 260f)
                quadTo(784f, 172f, 694.5f, 126f)
                quadTo(605f, 80f, 490f, 80f)
                quadTo(390.03f, 80f, 298.02f, 115.5f)
                quadTo(206f, 151f, 127f, 220f)
                lineTo(260f, 220f)
                lineTo(260f, 260f)
                lineTo(80f, 260f)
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
                moveTo(578f, 695f)
                close()
            }
        }.build()
        return _SwipeLeft2!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeLeft2: ImageVector? = null
