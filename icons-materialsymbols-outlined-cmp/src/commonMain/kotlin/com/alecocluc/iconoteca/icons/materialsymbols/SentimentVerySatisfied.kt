package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SentimentVerySatisfied: ImageVector
    get() {
        if (_SentimentVerySatisfied != null) {
            return _SentimentVerySatisfied!!
        }
        _SentimentVerySatisfied = ImageVector.Builder(
            name = "SentimentVerySatisfied",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(601.5f, 663.5f)
                quadTo(657f, 628f, 682f, 567f)
                lineTo(278f, 567f)
                quadTo(304f, 628f, 359f, 663.5f)
                quadTo(414f, 699f, 480f, 699f)
                quadTo(546f, 699f, 601.5f, 663.5f)
                close()
                moveTo(302f, 427f)
                lineTo(347f, 382f)
                lineTo(392f, 427f)
                lineTo(428f, 391f)
                lineTo(347f, 310f)
                lineTo(266f, 391f)
                lineTo(302f, 427f)
                close()
                moveTo(569f, 427f)
                lineTo(614f, 382f)
                lineTo(659f, 427f)
                lineTo(695f, 391f)
                lineTo(614f, 310f)
                lineTo(533f, 391f)
                lineTo(569f, 427f)
                close()
                moveTo(324f, 848.5f)
                quadTo(251f, 817f, 197f, 763f)
                quadTo(143f, 709f, 111.5f, 636f)
                quadTo(80f, 563f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197f, 197f)
                quadTo(251f, 143f, 324f, 111.5f)
                quadTo(397f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 563f, 848.5f, 636f)
                quadTo(817f, 709f, 763f, 763f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                quadTo(397f, 880f, 324f, 848.5f)
                close()
                moveTo(480f, 480f)
                close()
                moveTo(721f, 721f)
                quadTo(820f, 622f, 820f, 480f)
                quadTo(820f, 338f, 721f, 239f)
                quadTo(622f, 140f, 480f, 140f)
                quadTo(338f, 140f, 239f, 239f)
                quadTo(140f, 338f, 140f, 480f)
                quadTo(140f, 622f, 239f, 721f)
                quadTo(338f, 820f, 480f, 820f)
                quadTo(622f, 820f, 721f, 721f)
                close()
            }
        }.build()
        return _SentimentVerySatisfied!!
    }

@Suppress("ObjectPropertyName")
private var _SentimentVerySatisfied: ImageVector? = null
