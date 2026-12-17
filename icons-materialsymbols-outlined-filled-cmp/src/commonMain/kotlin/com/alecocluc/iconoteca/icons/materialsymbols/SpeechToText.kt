package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SpeechToText: ImageVector
    get() {
        if (_SpeechToText != null) {
            return _SpeechToText!!
        }
        _SpeechToText = ImageVector.Builder(
            name = "SpeechToText",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(689.57f, 390f)
                quadTo(661f, 390f, 640.5f, 369.5f)
                quadTo(620f, 349f, 620f, 320f)
                lineTo(620f, 160f)
                quadTo(620f, 131f, 640.56f, 110.5f)
                quadTo(661.13f, 90f, 690f, 90f)
                quadTo(719f, 90f, 739.5f, 110.5f)
                quadTo(760f, 131f, 760f, 160f)
                lineTo(760f, 320f)
                quadTo(760f, 349f, 739.5f, 369.5f)
                quadTo(719f, 390f, 689.57f, 390f)
                close()
                moveTo(180f, 880f)
                quadTo(155.25f, 880f, 137.63f, 862.37f)
                quadTo(120f, 844.75f, 120f, 820f)
                lineTo(120f, 140f)
                quadTo(120f, 115.25f, 137.63f, 97.62f)
                quadTo(155.25f, 80f, 180f, 80f)
                lineTo(520f, 80f)
                lineTo(520f, 140f)
                lineTo(180f, 140f)
                lineTo(180f, 820f)
                lineTo(660f, 820f)
                lineTo(660f, 710f)
                lineTo(720f, 710f)
                lineTo(720f, 820f)
                quadTo(720f, 844.75f, 702.38f, 862.37f)
                quadTo(684.75f, 880f, 660f, 880f)
                lineTo(180f, 880f)
                close()
                moveTo(280f, 710f)
                lineTo(280f, 650f)
                lineTo(560f, 650f)
                lineTo(560f, 710f)
                lineTo(280f, 710f)
                close()
                moveTo(280f, 590f)
                lineTo(280f, 530f)
                lineTo(480f, 530f)
                lineTo(480f, 590f)
                lineTo(280f, 590f)
                close()
                moveTo(720f, 630f)
                lineTo(660f, 630f)
                lineTo(660f, 528f)
                quadTo(584f, 517f, 532f, 458f)
                quadTo(480f, 399f, 480f, 320f)
                lineTo(540f, 320f)
                quadTo(540f, 382f, 583.88f, 426f)
                quadTo(627.77f, 470f, 689.85f, 470f)
                quadTo(753f, 470f, 796.5f, 426.07f)
                quadTo(840f, 382.14f, 840f, 320f)
                lineTo(900f, 320f)
                quadTo(900f, 399f, 848.5f, 458f)
                quadTo(797f, 517f, 720f, 528f)
                lineTo(720f, 630f)
                close()
            }
        }.build()
        return _SpeechToText!!
    }

@Suppress("ObjectPropertyName")
private var _SpeechToText: ImageVector? = null
