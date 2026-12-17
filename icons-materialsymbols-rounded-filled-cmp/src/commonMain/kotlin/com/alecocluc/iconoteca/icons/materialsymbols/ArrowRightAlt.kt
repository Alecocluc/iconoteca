package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ArrowRightAlt: ImageVector
    get() {
        if (_ArrowRightAlt != null) {
            return _ArrowRightAlt!!
        }
        _ArrowRightAlt = ImageVector.Builder(
            name = "ArrowRightAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(685f, 508f)
                lineTo(190f, 508f)
                quadTo(177f, 508f, 168.5f, 499.5f)
                quadTo(160f, 491f, 160f, 478f)
                quadTo(160f, 465f, 168.5f, 456.5f)
                quadTo(177f, 448f, 190f, 448f)
                lineTo(685f, 448f)
                lineTo(537f, 300f)
                quadTo(528f, 291f, 528.5f, 279f)
                quadTo(529f, 267f, 538f, 258f)
                quadTo(547f, 249f, 559f, 249f)
                quadTo(571f, 249f, 580f, 258f)
                lineTo(779f, 457f)
                quadTo(784f, 462f, 786f, 467f)
                quadTo(788f, 472f, 788f, 478f)
                quadTo(788f, 484f, 786f, 489f)
                quadTo(784f, 494f, 779f, 499f)
                lineTo(581f, 697f)
                quadTo(572f, 706f, 560f, 706f)
                quadTo(548f, 706f, 539f, 697f)
                quadTo(530f, 688f, 530f, 675.5f)
                quadTo(530f, 663f, 539f, 654f)
                lineTo(685f, 508f)
                close()
            }
        }.build()
        return _ArrowRightAlt!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRightAlt: ImageVector? = null
