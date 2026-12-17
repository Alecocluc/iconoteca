package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Lightbulb2: ImageVector
    get() {
        if (_Lightbulb2 != null) {
            return _Lightbulb2!!
        }
        _Lightbulb2 = ImageVector.Builder(
            name = "Lightbulb2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(385f, 720f)
                quadTo(360.25f, 720f, 342.63f, 702.37f)
                quadTo(325f, 684.75f, 325f, 660f)
                lineTo(325f, 593f)
                quadTo(265.63f, 552.98f, 232.81f, 490.39f)
                quadTo(200f, 427.8f, 200f, 357f)
                quadTo(200f, 241.25f, 282f, 160.63f)
                quadTo(364f, 80f, 480.5f, 80f)
                quadTo(597f, 80f, 678.5f, 161.5f)
                quadTo(760f, 243f, 760f, 360f)
                quadTo(760f, 431f, 727f, 492.5f)
                quadTo(694f, 554f, 635f, 593f)
                lineTo(635f, 660f)
                quadTo(635f, 684.75f, 617.38f, 702.37f)
                quadTo(599.75f, 720f, 575f, 720f)
                lineTo(385f, 720f)
                close()
                moveTo(397f, 880f)
                quadTo(384.25f, 880f, 375.63f, 871.32f)
                quadTo(367f, 862.65f, 367f, 849.82f)
                quadTo(367f, 837f, 375.63f, 828.5f)
                quadTo(384.25f, 820f, 397f, 820f)
                lineTo(564f, 820f)
                quadTo(576.75f, 820f, 585.38f, 828.68f)
                quadTo(594f, 837.35f, 594f, 850.18f)
                quadTo(594f, 863f, 585.38f, 871.5f)
                quadTo(576.75f, 880f, 564f, 880f)
                lineTo(397f, 880f)
                close()
            }
        }.build()
        return _Lightbulb2!!
    }

@Suppress("ObjectPropertyName")
private var _Lightbulb2: ImageVector? = null
