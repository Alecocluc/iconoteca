package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.RequestQuote: ImageVector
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
                lineTo(570f, 719f)
                quadTo(582.75f, 719f, 591.38f, 710.37f)
                quadTo(600f, 701.75f, 600f, 689f)
                lineTo(600f, 559f)
                quadTo(600f, 546.25f, 591.38f, 537.62f)
                quadTo(582.75f, 529f, 570f, 529f)
                lineTo(420f, 529f)
                lineTo(420f, 459f)
                lineTo(600f, 459f)
                lineTo(600f, 399f)
                lineTo(510f, 399f)
                lineTo(510f, 359f)
                lineTo(450f, 359f)
                lineTo(450f, 399f)
                lineTo(390f, 399f)
                quadTo(377.25f, 399f, 368.63f, 407.62f)
                quadTo(360f, 416.25f, 360f, 429f)
                lineTo(360f, 559f)
                quadTo(360f, 571.75f, 368.63f, 580.37f)
                quadTo(377.25f, 589f, 390f, 589f)
                lineTo(540f, 589f)
                lineTo(540f, 659f)
                lineTo(360f, 659f)
                lineTo(360f, 719f)
                lineTo(450f, 719f)
                lineTo(450f, 759f)
                close()
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(581f, 80f)
                lineTo(800f, 299f)
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(531f, 299f)
                lineTo(531f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 299f)
                lineTo(531f, 299f)
                close()
                moveTo(220f, 140f)
                lineTo(220f, 299f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(220f, 140f)
                close()
            }
        }.build()
        return _RequestQuote!!
    }

@Suppress("ObjectPropertyName")
private var _RequestQuote: ImageVector? = null
