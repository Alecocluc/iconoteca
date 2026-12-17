package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PersonBook: ImageVector
    get() {
        if (_PersonBook != null) {
            return _PersonBook!!
        }
        _PersonBook = ImageVector.Builder(
            name = "PersonBook",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(340.5f, 682.5f)
                quadTo(275f, 707f, 220f, 749f)
                lineTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 749f)
                quadTo(685f, 707f, 619.5f, 682.5f)
                quadTo(554f, 658f, 480f, 658f)
                quadTo(406f, 658f, 340.5f, 682.5f)
                close()
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(740f, 80f)
                quadTo(764f, 80f, 782f, 98f)
                quadTo(800f, 116f, 800f, 140f)
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(580f, 539f)
                quadTo(620f, 499f, 620f, 441f)
                quadTo(620f, 383f, 580f, 343f)
                quadTo(540f, 303f, 482f, 303f)
                quadTo(424f, 303f, 384f, 343f)
                quadTo(344f, 383f, 344f, 441f)
                quadTo(344f, 499f, 384f, 539f)
                quadTo(424f, 579f, 482f, 579f)
                quadTo(540f, 579f, 580f, 539f)
                close()
            }
        }.build()
        return _PersonBook!!
    }

@Suppress("ObjectPropertyName")
private var _PersonBook: ImageVector? = null
