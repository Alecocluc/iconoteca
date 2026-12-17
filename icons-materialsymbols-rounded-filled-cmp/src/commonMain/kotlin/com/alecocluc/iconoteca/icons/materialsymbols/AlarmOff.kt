package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AlarmOff: ImageVector
    get() {
        if (_AlarmOff != null) {
            return _AlarmOff!!
        }
        _AlarmOff = ImageVector.Builder(
            name = "AlarmOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(746f, 663f)
                lineTo(328f, 245f)
                quadTo(314f, 231f, 317.5f, 212.5f)
                quadTo(321f, 194f, 338f, 186f)
                quadTo(368f, 173f, 400f, 167f)
                quadTo(432f, 161f, 466f, 161f)
                quadTo(541f, 161f, 607.5f, 188.5f)
                quadTo(674f, 216f, 724f, 264f)
                quadTo(774f, 312f, 803f, 377.5f)
                quadTo(832f, 443f, 831f, 519f)
                quadTo(831f, 553f, 824.5f, 587f)
                quadTo(818f, 621f, 805f, 653f)
                quadTo(798f, 671f, 779f, 674f)
                quadTo(760f, 677f, 746f, 663f)
                close()
                moveTo(711f, 155f)
                quadTo(702f, 146f, 702.5f, 133.5f)
                quadTo(703f, 121f, 714f, 112f)
                quadTo(723f, 104f, 734.5f, 104.5f)
                quadTo(746f, 105f, 754f, 113f)
                lineTo(876f, 230f)
                quadTo(886f, 239f, 886f, 252f)
                quadTo(886f, 265f, 876f, 275f)
                quadTo(866f, 285f, 853f, 285f)
                quadTo(840f, 285f, 830f, 275f)
                lineTo(711f, 155f)
                close()
                moveTo(472f, 880f)
                quadTo(398f, 880f, 333f, 852f)
                quadTo(268f, 824f, 220f, 775f)
                quadTo(172f, 726f, 144f, 660f)
                quadTo(116f, 594f, 116f, 518f)
                quadTo(116f, 454f, 137f, 397f)
                quadTo(158f, 340f, 202f, 286f)
                lineTo(150f, 234f)
                lineTo(113f, 271f)
                quadTo(104f, 280f, 91f, 279.5f)
                quadTo(78f, 279f, 69f, 270f)
                quadTo(60f, 261f, 60f, 247.5f)
                quadTo(60f, 234f, 69f, 225f)
                lineTo(105f, 189f)
                lineTo(56f, 140f)
                quadTo(47f, 131f, 47f, 119f)
                quadTo(47f, 107f, 56f, 98f)
                quadTo(65f, 89f, 77.5f, 89f)
                quadTo(90f, 89f, 99f, 98f)
                lineTo(863f, 864f)
                quadTo(872f, 873f, 872f, 885f)
                quadTo(872f, 897f, 863f, 906f)
                quadTo(854f, 915f, 841.5f, 915f)
                quadTo(829f, 915f, 820f, 906f)
                lineTo(708f, 795f)
                quadTo(663f, 835f, 601f, 857.5f)
                quadTo(539f, 880f, 472f, 880f)
                close()
            }
        }.build()
        return _AlarmOff!!
    }

@Suppress("ObjectPropertyName")
private var _AlarmOff: ImageVector? = null
