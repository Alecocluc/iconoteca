package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.RequestQuote: ImageVector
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
                moveTo(450f, 759f)
                lineTo(510f, 759f)
                lineTo(510f, 719f)
                lineTo(570f, 719f)
                quadTo(583f, 719f, 591.5f, 710.5f)
                quadTo(600f, 702f, 600f, 689f)
                lineTo(600f, 559f)
                quadTo(600f, 546f, 591.5f, 537.5f)
                quadTo(583f, 529f, 570f, 529f)
                lineTo(420f, 529f)
                lineTo(420f, 459f)
                lineTo(600f, 459f)
                lineTo(600f, 399f)
                lineTo(510f, 399f)
                lineTo(510f, 359f)
                lineTo(450f, 359f)
                lineTo(450f, 399f)
                lineTo(390f, 399f)
                quadTo(377f, 399f, 368.5f, 407.5f)
                quadTo(360f, 416f, 360f, 429f)
                lineTo(360f, 559f)
                quadTo(360f, 572f, 368.5f, 580.5f)
                quadTo(377f, 589f, 390f, 589f)
                lineTo(540f, 589f)
                lineTo(540f, 659f)
                lineTo(360f, 659f)
                lineTo(360f, 719f)
                lineTo(450f, 719f)
                lineTo(450f, 759f)
                close()
                moveTo(556f, 299f)
                lineTo(715f, 299f)
                lineTo(556f, 140f)
                lineTo(556f, 299f)
                close()
            }
        }.build()
        return _RequestQuote!!
    }

@Suppress("ObjectPropertyName")
private var _RequestQuote: ImageVector? = null
