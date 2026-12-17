package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SleepScore: ImageVector
    get() {
        if (_SleepScore != null) {
            return _SleepScore!!
        }
        _SleepScore = ImageVector.Builder(
            name = "SleepScore",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(616f, 73f)
                quadTo(728f, 73f, 807f, 152f)
                quadTo(886f, 231f, 886f, 343f)
                lineTo(826f, 343f)
                quadTo(826f, 301f, 810.5f, 264f)
                quadTo(795f, 227f, 768f, 198f)
                lineTo(728f, 264f)
                quadTo(719f, 280f, 708f, 299f)
                quadTo(697f, 318f, 684f, 331f)
                quadTo(672f, 343f, 655.5f, 343f)
                quadTo(639f, 343f, 627f, 331f)
                quadTo(615f, 319f, 615.5f, 303f)
                quadTo(616f, 287f, 628f, 275f)
                quadTo(641f, 262f, 659.5f, 250.5f)
                quadTo(678f, 239f, 694f, 230f)
                lineTo(761f, 191f)
                quadTo(732f, 164f, 695f, 148.5f)
                quadTo(658f, 133f, 616f, 133f)
                lineTo(616f, 73f)
                close()
                moveTo(483f, 880f)
                quadTo(399f, 880f, 325.5f, 848f)
                quadTo(252f, 816f, 197.5f, 761.5f)
                quadTo(143f, 707f, 111f, 633.5f)
                quadTo(79f, 560f, 79f, 476f)
                quadTo(79f, 330f, 172f, 218.5f)
                quadTo(265f, 107f, 409f, 80f)
                quadTo(391f, 178f, 420f, 272.5f)
                quadTo(449f, 367f, 520f, 438f)
                quadTo(591f, 509f, 685.5f, 538.5f)
                quadTo(780f, 568f, 879f, 550f)
                quadTo(853f, 694f, 741f, 787f)
                quadTo(629f, 880f, 483f, 880f)
                close()
            }
        }.build()
        return _SleepScore!!
    }

@Suppress("ObjectPropertyName")
private var _SleepScore: ImageVector? = null
