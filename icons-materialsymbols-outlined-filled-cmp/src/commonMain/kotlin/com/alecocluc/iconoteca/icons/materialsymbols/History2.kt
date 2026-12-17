package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.History2: ImageVector
    get() {
        if (_History2 != null) {
            return _History2!!
        }
        _History2 = ImageVector.Builder(
            name = "History2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(325f, 880f, 211.5f, 778f)
                quadTo(98f, 676f, 83f, 523f)
                lineTo(143f, 523f)
                quadTo(159f, 651f, 255f, 735.5f)
                quadTo(351f, 820f, 480f, 820f)
                quadTo(622f, 820f, 721f, 721f)
                quadTo(820f, 622f, 820f, 480f)
                quadTo(820f, 338f, 721f, 239f)
                quadTo(622f, 140f, 480f, 140f)
                quadTo(384f, 140f, 301.5f, 191f)
                quadTo(219f, 242f, 177f, 327f)
                lineTo(304f, 327f)
                lineTo(304f, 387f)
                lineTo(91f, 387f)
                quadTo(123f, 251f, 231.5f, 165.5f)
                quadTo(340f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 563f, 848.5f, 636f)
                quadTo(817f, 709f, 763f, 763f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
                moveTo(595f, 637f)
                lineTo(450f, 492f)
                lineTo(450f, 286f)
                lineTo(510f, 286f)
                lineTo(510f, 468f)
                lineTo(637f, 595f)
                lineTo(595f, 637f)
                close()
            }
        }.build()
        return _History2!!
    }

@Suppress("ObjectPropertyName")
private var _History2: ImageVector? = null
