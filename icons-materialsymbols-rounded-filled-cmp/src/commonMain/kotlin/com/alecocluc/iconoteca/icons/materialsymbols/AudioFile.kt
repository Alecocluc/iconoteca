package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AudioFile: ImageVector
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
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(556f, 80f)
                quadTo(568f, 80f, 579.5f, 85f)
                quadTo(591f, 90f, 599f, 98f)
                lineTo(782f, 281f)
                quadTo(790f, 289f, 795f, 300.5f)
                quadTo(800f, 312f, 800f, 324f)
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(551f, 296f)
                quadTo(551f, 309f, 559.5f, 317.5f)
                quadTo(568f, 326f, 581f, 326f)
                lineTo(740f, 326f)
                lineTo(551f, 140f)
                lineTo(551f, 296f)
                close()
                moveTo(427f, 768f)
                quadTo(468f, 768f, 497f, 739.5f)
                quadTo(526f, 711f, 526f, 670f)
                lineTo(526f, 468f)
                lineTo(612f, 468f)
                quadTo(625f, 468f, 633.5f, 459.5f)
                quadTo(642f, 451f, 642f, 438f)
                quadTo(642f, 425f, 633.5f, 416.5f)
                quadTo(625f, 408f, 612f, 408f)
                lineTo(516f, 408f)
                quadTo(503f, 408f, 494.5f, 416.5f)
                quadTo(486f, 425f, 486f, 438f)
                lineTo(486f, 595f)
                quadTo(475f, 586f, 459.5f, 581f)
                quadTo(444f, 576f, 427f, 576f)
                quadTo(388f, 576f, 361f, 603.5f)
                quadTo(334f, 631f, 334f, 670f)
                quadTo(334f, 710f, 361f, 739f)
                quadTo(388f, 768f, 427f, 768f)
                close()
            }
        }.build()
        return _AudioFile!!
    }

@Suppress("ObjectPropertyName")
private var _AudioFile: ImageVector? = null
