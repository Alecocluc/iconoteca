package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.AudioFile: ImageVector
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
                lineTo(642f, 468f)
                lineTo(642f, 408f)
                lineTo(486f, 408f)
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
                lineTo(581f, 80f)
                lineTo(800f, 299f)
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(551f, 326f)
                lineTo(551f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 326f)
                lineTo(551f, 326f)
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
