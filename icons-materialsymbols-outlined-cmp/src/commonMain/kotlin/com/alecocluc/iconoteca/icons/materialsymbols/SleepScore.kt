package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SleepScore: ImageVector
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
                quadTo(826f, 301f, 810.43f, 263.98f)
                quadTo(794.85f, 226.97f, 768f, 198f)
                lineTo(728f, 264f)
                quadTo(718.61f, 280f, 707.8f, 299f)
                quadTo(697f, 318f, 684f, 331f)
                quadTo(672f, 343f, 655.38f, 343f)
                quadTo(638.75f, 343f, 626.88f, 331f)
                quadTo(615f, 319f, 615.5f, 303f)
                quadTo(616f, 287f, 628f, 275f)
                quadTo(641f, 262f, 659.5f, 250.5f)
                quadTo(678f, 239f, 694f, 230f)
                lineTo(761f, 191f)
                quadTo(732.03f, 164.15f, 695.02f, 148.57f)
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
                quadTo(391f, 178f, 420f, 272.63f)
                quadTo(449f, 367.27f, 520f, 438.37f)
                quadTo(591f, 509.47f, 685.5f, 538.51f)
                quadTo(780f, 567.55f, 879f, 549.53f)
                quadTo(853f, 693.73f, 741f, 786.87f)
                quadTo(629f, 880f, 483f, 880f)
                close()
                moveTo(483f, 820f)
                quadTo(583f, 820f, 665f, 763f)
                quadTo(747f, 706f, 797f, 618f)
                quadTo(707f, 610f, 624f, 576.5f)
                quadTo(541f, 543f, 477.5f, 480f)
                quadTo(414f, 417f, 381f, 334.5f)
                quadTo(348f, 252f, 340f, 163f)
                quadTo(252f, 211f, 195.5f, 293.5f)
                quadTo(139f, 376f, 139f, 476f)
                quadTo(139f, 619.33f, 239.33f, 719.67f)
                quadTo(339.67f, 820f, 483f, 820f)
                close()
                moveTo(477f, 480f)
                close()
            }
        }.build()
        return _SleepScore!!
    }

@Suppress("ObjectPropertyName")
private var _SleepScore: ImageVector? = null
