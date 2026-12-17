package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.LineCurve: ImageVector
    get() {
        if (_LineCurve != null) {
            return _LineCurve!!
        }
        _LineCurve = ImageVector.Builder(
            name = "LineCurve",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(760f, 800f)
                quadTo(746f, 800f, 738f, 789f)
                quadTo(730f, 778f, 729f, 764f)
                quadTo(722f, 657f, 678f, 563f)
                quadTo(634f, 469f, 563f, 397.5f)
                quadTo(492f, 326f, 398f, 282f)
                quadTo(304f, 238f, 197f, 231f)
                quadTo(183f, 230f, 171.5f, 222f)
                quadTo(160f, 214f, 160f, 200f)
                quadTo(160f, 186f, 172.5f, 178f)
                quadTo(185f, 170f, 201f, 171f)
                quadTo(319f, 178f, 423f, 227f)
                quadTo(527f, 276f, 605.5f, 354.5f)
                quadTo(684f, 433f, 733f, 537f)
                quadTo(782f, 641f, 789f, 760f)
                quadTo(790f, 775f, 782f, 787.5f)
                quadTo(774f, 800f, 760f, 800f)
                close()
            }
        }.build()
        return _LineCurve!!
    }

@Suppress("ObjectPropertyName")
private var _LineCurve: ImageVector? = null
