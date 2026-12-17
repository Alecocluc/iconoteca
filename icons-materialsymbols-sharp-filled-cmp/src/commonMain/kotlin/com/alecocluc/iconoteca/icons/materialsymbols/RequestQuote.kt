package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.RequestQuote: ImageVector
    get() {
        if (_RequestQuote != null) {
            return _RequestQuote!!
        }
        _RequestQuote = ImageVector.Builder(
            name = "RequestQuote",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 759f)
                lineTo(510f, 759f)
                lineTo(510f, 719f)
                lineTo(600f, 719f)
                lineTo(600f, 529f)
                lineTo(420f, 529f)
                lineTo(420f, 459f)
                lineTo(600f, 459f)
                lineTo(600f, 399f)
                lineTo(510f, 399f)
                lineTo(510f, 359f)
                lineTo(450f, 359f)
                lineTo(450f, 399f)
                lineTo(360f, 399f)
                lineTo(360f, 589f)
                lineTo(540f, 589f)
                lineTo(540f, 659f)
                lineTo(360f, 659f)
                lineTo(360f, 719f)
                lineTo(450f, 719f)
                lineTo(450f, 759f)
                close()
                moveTo(160f, 880f)
                lineTo(160f, 80f)
                lineTo(581f, 80f)
                lineTo(800f, 299f)
                lineTo(800f, 880f)
                lineTo(160f, 880f)
                close()
                moveTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 326f)
                lineTo(554f, 326f)
                lineTo(554f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                close()
                moveTo(220f, 140f)
                lineTo(554f, 140f)
                lineTo(554f, 326f)
                lineTo(740f, 326f)
                lineTo(554f, 140f)
                lineTo(554f, 326f)
                lineTo(740f, 326f)
                lineTo(740f, 820f)
                lineTo(220f, 820f)
                lineTo(220f, 140f)
                close()
            }
        }.build()
        return _RequestQuote!!
    }

@Suppress("ObjectPropertyName")
private var _RequestQuote: ImageVector? = null
