package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TextToSpeech: ImageVector
    get() {
        if (_TextToSpeech != null) {
            return _TextToSpeech!!
        }
        _TextToSpeech = ImageVector.Builder(
            name = "TextToSpeech",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 880f)
                quadTo(115.25f, 880f, 97.63f, 862.37f)
                quadTo(80f, 844.75f, 80f, 820f)
                lineTo(80f, 140f)
                quadTo(80f, 115.25f, 97.63f, 97.62f)
                quadTo(115.25f, 80f, 140f, 80f)
                lineTo(486f, 80f)
                lineTo(426f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 820f)
                lineTo(620f, 820f)
                lineTo(620f, 710f)
                lineTo(680f, 710f)
                lineTo(680f, 820f)
                quadTo(680f, 844.75f, 662.38f, 862.37f)
                quadTo(644.75f, 880f, 620f, 880f)
                lineTo(140f, 880f)
                close()
                moveTo(240f, 710f)
                lineTo(240f, 650f)
                lineTo(520f, 650f)
                lineTo(520f, 710f)
                lineTo(240f, 710f)
                close()
                moveTo(240f, 590f)
                lineTo(240f, 530f)
                lineTo(440f, 530f)
                lineTo(440f, 590f)
                lineTo(240f, 590f)
                close()
                moveTo(620f, 600f)
                lineTo(460f, 440f)
                lineTo(320f, 440f)
                lineTo(320f, 240f)
                lineTo(460f, 240f)
                lineTo(620f, 80f)
                lineTo(620f, 600f)
                close()
                moveTo(680f, 508f)
                lineTo(680f, 162f)
                quadTo(736f, 183f, 768f, 236f)
                quadTo(800f, 289f, 800f, 340f)
                quadTo(800f, 391f, 765f, 441f)
                quadTo(730f, 491f, 680f, 508f)
                close()
                moveTo(680f, 650f)
                lineTo(680f, 588f)
                quadTo(750f, 563f, 805f, 498f)
                quadTo(860f, 433f, 860f, 340f)
                quadTo(860f, 247f, 805f, 182f)
                quadTo(750f, 117f, 680f, 92f)
                lineTo(680f, 30f)
                quadTo(782f, 57f, 851f, 142.5f)
                quadTo(920f, 228f, 920f, 340f)
                quadTo(920f, 452f, 851f, 537.5f)
                quadTo(782f, 623f, 680f, 650f)
                close()
            }
        }.build()
        return _TextToSpeech!!
    }

@Suppress("ObjectPropertyName")
private var _TextToSpeech: ImageVector? = null
