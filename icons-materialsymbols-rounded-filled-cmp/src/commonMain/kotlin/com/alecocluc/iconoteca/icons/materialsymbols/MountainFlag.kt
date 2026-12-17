package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MountainFlag: ImageVector
    get() {
        if (_MountainFlag != null) {
            return _MountainFlag!!
        }
        _MountainFlag = ImageVector.Builder(
            name = "MountainFlag",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(276f, 482f)
                lineTo(320f, 394f)
                quadTo(328f, 378f, 342f, 369f)
                quadTo(356f, 360f, 373f, 360f)
                lineTo(450f, 360f)
                lineTo(450f, 110f)
                quadTo(450f, 97f, 458.5f, 88.5f)
                quadTo(467f, 80f, 480f, 80f)
                lineTo(680f, 80f)
                quadTo(688f, 80f, 692.5f, 87f)
                quadTo(697f, 94f, 693f, 102f)
                lineTo(672f, 143f)
                quadTo(670f, 146f, 670f, 150f)
                quadTo(670f, 154f, 672f, 157f)
                lineTo(693f, 198f)
                quadTo(697f, 206f, 692.5f, 213f)
                quadTo(688f, 220f, 680f, 220f)
                lineTo(510f, 220f)
                lineTo(510f, 360f)
                lineTo(583f, 360f)
                quadTo(600f, 360f, 614.5f, 369f)
                quadTo(629f, 378f, 637f, 393f)
                lineTo(681f, 483f)
                lineTo(557f, 566f)
                lineTo(480f, 526f)
                lineTo(402f, 565f)
                lineTo(276f, 482f)
                close()
                moveTo(177f, 880f)
                quadTo(144f, 880f, 126f, 851.5f)
                quadTo(108f, 823f, 123f, 793f)
                lineTo(250f, 536f)
                lineTo(398f, 634f)
                lineTo(480f, 594f)
                lineTo(562f, 635f)
                lineTo(709f, 538f)
                lineTo(837f, 793f)
                quadTo(852f, 823f, 834.5f, 851.5f)
                quadTo(817f, 880f, 783f, 880f)
                lineTo(177f, 880f)
                close()
            }
        }.build()
        return _MountainFlag!!
    }

@Suppress("ObjectPropertyName")
private var _MountainFlag: ImageVector? = null
