package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MobileHandOff: ImageVector
    get() {
        if (_MobileHandOff != null) {
            return _MobileHandOff!!
        }
        _MobileHandOff = ImageVector.Builder(
            name = "MobileHandOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 880f)
                quadTo(195f, 880f, 177.5f, 862.5f)
                quadTo(160f, 845f, 160f, 820f)
                lineTo(160f, 239f)
                lineTo(31f, 110f)
                lineTo(74f, 67f)
                lineTo(881f, 874f)
                lineTo(838f, 917f)
                lineTo(492f, 571f)
                quadTo(457f, 557f, 426.5f, 557.5f)
                quadTo(396f, 558f, 367f, 587f)
                lineTo(319f, 638f)
                lineTo(522f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(578f, 487f)
                lineTo(185f, 92f)
                quadTo(193f, 87f, 201.5f, 83.5f)
                quadTo(210f, 80f, 220f, 80f)
                lineTo(618f, 80f)
                quadTo(643f, 80f, 660.5f, 97.5f)
                quadTo(678f, 115f, 678f, 140f)
                lineTo(678f, 260f)
                lineTo(578f, 260f)
                lineTo(578f, 487f)
                close()
                moveTo(440.5f, 271.5f)
                quadTo(449f, 263f, 449f, 250f)
                quadTo(449f, 237f, 440.5f, 228.5f)
                quadTo(432f, 220f, 419f, 220f)
                quadTo(406f, 220f, 397.5f, 228.5f)
                quadTo(389f, 237f, 389f, 250f)
                quadTo(389f, 263f, 397.5f, 271.5f)
                quadTo(406f, 280f, 419f, 280f)
                quadTo(432f, 280f, 440.5f, 271.5f)
                close()
                moveTo(800f, 707f)
                lineTo(638f, 545f)
                lineTo(638f, 320f)
                lineTo(678f, 320f)
                quadTo(729f, 320f, 764.5f, 354.5f)
                quadTo(800f, 389f, 800f, 440f)
                lineTo(800f, 707f)
                close()
                moveTo(637f, 880f)
                quadTo(620f, 880f, 605f, 874f)
                quadTo(590f, 868f, 579f, 855f)
                lineTo(399f, 640f)
                lineTo(410f, 629f)
                quadTo(418f, 621f, 429.5f, 618f)
                quadTo(441f, 615f, 452f, 620f)
                lineTo(748f, 741f)
                lineTo(796f, 789f)
                quadTo(786f, 828f, 754f, 854f)
                quadTo(722f, 880f, 680f, 880f)
                lineTo(637f, 880f)
                close()
            }
        }.build()
        return _MobileHandOff!!
    }

@Suppress("ObjectPropertyName")
private var _MobileHandOff: ImageVector? = null
