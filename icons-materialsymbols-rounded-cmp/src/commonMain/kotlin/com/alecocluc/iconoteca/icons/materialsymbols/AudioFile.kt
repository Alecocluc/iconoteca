package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.AudioFile: ImageVector
    get() {
        if (_AudioFile != null) {
            return _AudioFile!!
        }
        _AudioFile = ImageVector.Builder(
            name = "AudioFile",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(427f, 768f)
                quadTo(468f, 768f, 497f, 739.69f)
                quadTo(526f, 711.38f, 526f, 670f)
                lineTo(526f, 468f)
                lineTo(612f, 468f)
                quadTo(624.75f, 468f, 633.38f, 459.32f)
                quadTo(642f, 450.65f, 642f, 437.82f)
                quadTo(642f, 425f, 633.38f, 416.5f)
                quadTo(624.75f, 408f, 612f, 408f)
                lineTo(516f, 408f)
                quadTo(503.25f, 408f, 494.63f, 416.62f)
                quadTo(486f, 425.25f, 486f, 438f)
                lineTo(486f, 595f)
                quadTo(475f, 586f, 459.62f, 581f)
                quadTo(444.23f, 576f, 427f, 576f)
                quadTo(387.73f, 576f, 360.87f, 603.5f)
                quadTo(334f, 631f, 334f, 670.5f)
                quadTo(334f, 710f, 360.87f, 739f)
                quadTo(387.73f, 768f, 427f, 768f)
                close()
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(556f, 80f)
                quadTo(568.44f, 80f, 579.72f, 85f)
                quadTo(591f, 90f, 599f, 98f)
                lineTo(782f, 281f)
                quadTo(790f, 289f, 795f, 300.28f)
                quadTo(800f, 311.56f, 800f, 324f)
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(551f, 296f)
                lineTo(551f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 326f)
                lineTo(581f, 326f)
                quadTo(568.25f, 326f, 559.63f, 317.37f)
                quadTo(551f, 308.75f, 551f, 296f)
                close()
                moveTo(220f, 140f)
                lineTo(220f, 326f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(220f, 140f)
                close()
            }
        }.build()
        return _AudioFile!!
    }

@Suppress("ObjectPropertyName")
private var _AudioFile: ImageVector? = null
