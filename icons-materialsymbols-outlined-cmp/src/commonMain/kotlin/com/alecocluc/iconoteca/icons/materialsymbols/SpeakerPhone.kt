package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SpeakerPhone: ImageVector
    get() {
        if (_SpeakerPhone != null) {
            return _SpeakerPhone!!
        }
        _SpeakerPhone = ImageVector.Builder(
            name = "SpeakerPhone",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(295f, 287f)
                lineTo(252f, 244f)
                quadTo(296f, 205f, 354.5f, 182f)
                quadTo(413f, 159f, 480f, 159f)
                quadTo(547f, 159f, 605.5f, 182f)
                quadTo(664f, 205f, 708f, 244f)
                lineTo(665f, 287f)
                quadTo(626f, 252f, 578f, 235.5f)
                quadTo(530f, 219f, 480f, 219f)
                quadTo(430f, 219f, 382f, 235.5f)
                quadTo(334f, 252f, 295f, 287f)
                close()
                moveTo(213f, 204f)
                lineTo(170f, 161f)
                quadTo(228f, 107f, 310f, 73f)
                quadTo(392f, 39f, 480f, 39f)
                quadTo(568f, 39f, 650f, 73f)
                quadTo(732f, 107f, 790f, 161f)
                lineTo(747f, 204f)
                quadTo(693f, 155f, 625.5f, 127f)
                quadTo(558f, 99f, 480f, 99f)
                quadTo(402f, 99f, 334.5f, 127f)
                quadTo(267f, 155f, 213f, 204f)
                close()
                moveTo(369f, 880f)
                quadTo(345f, 880f, 327f, 862f)
                quadTo(309f, 844f, 309f, 820f)
                lineTo(309f, 441f)
                quadTo(309f, 417f, 327f, 399f)
                quadTo(345f, 381f, 369f, 381f)
                lineTo(590f, 381f)
                quadTo(614f, 381f, 632f, 399f)
                quadTo(650f, 417f, 650f, 441f)
                lineTo(650f, 820f)
                quadTo(650f, 844f, 632f, 862f)
                quadTo(614f, 880f, 590f, 880f)
                lineTo(369f, 880f)
                close()
                moveTo(590f, 820f)
                lineTo(590f, 441f)
                lineTo(369f, 441f)
                lineTo(369f, 820f)
                lineTo(590f, 820f)
                close()
                moveTo(590f, 820f)
                lineTo(369f, 820f)
                lineTo(590f, 820f)
                close()
            }
        }.build()
        return _SpeakerPhone!!
    }

@Suppress("ObjectPropertyName")
private var _SpeakerPhone: ImageVector? = null
