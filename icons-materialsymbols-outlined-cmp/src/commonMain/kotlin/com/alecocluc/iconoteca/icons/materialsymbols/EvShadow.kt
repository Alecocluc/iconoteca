package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.EvShadow: ImageVector
    get() {
        if (_EvShadow != null) {
            return _EvShadow!!
        }
        _EvShadow = ImageVector.Builder(
            name = "EvShadow",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(383f, 635f)
                lineTo(748f, 270f)
                quadTo(734f, 253f, 718f, 238f)
                quadTo(702f, 223f, 685f, 209f)
                lineTo(351f, 543f)
                quadTo(356f, 568f, 364f, 590.5f)
                quadTo(372f, 613f, 383f, 635f)
                close()
                moveTo(799f, 597f)
                quadTo(818f, 548f, 820f, 494f)
                lineTo(531f, 784f)
                quadTo(542f, 789f, 555.5f, 795f)
                quadTo(569f, 801f, 580f, 805f)
                quadTo(631f, 789f, 673.5f, 759.5f)
                quadTo(716f, 730f, 748f, 688f)
                quadTo(780f, 646f, 799f, 597f)
                close()
                moveTo(140f, 480f)
                quadTo(140f, 620f, 237.5f, 719f)
                quadTo(335f, 818f, 475f, 820f)
                quadTo(389f, 766f, 337f, 677.5f)
                quadTo(285f, 589f, 285f, 480f)
                quadTo(285f, 371f, 337.5f, 282.5f)
                quadTo(390f, 194f, 476f, 140f)
                quadTo(336f, 142f, 238f, 240.5f)
                quadTo(140f, 339f, 140f, 480f)
                close()
                moveTo(478f, 751f)
                lineTo(814f, 415f)
                quadTo(809f, 390f, 800.5f, 367f)
                quadTo(792f, 344f, 781f, 322f)
                lineTo(416f, 687f)
                quadTo(435f, 711f, 446.5f, 722.5f)
                quadTo(458f, 734f, 478f, 751f)
                close()
                moveTo(324f, 848.5f)
                quadTo(251f, 817f, 197f, 763f)
                quadTo(143f, 709f, 111.5f, 636f)
                quadTo(80f, 563f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197f, 197f)
                quadTo(251f, 143f, 324f, 111.5f)
                quadTo(397f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 563f, 848.5f, 636f)
                quadTo(817f, 709f, 763f, 763f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                quadTo(397f, 880f, 324f, 848.5f)
                close()
                moveTo(345f, 465f)
                lineTo(633f, 176f)
                quadTo(621f, 170f, 609f, 165f)
                quadTo(597f, 160f, 584f, 156f)
                quadTo(483f, 187f, 416.5f, 271.5f)
                quadTo(350f, 356f, 345f, 465f)
                close()
                moveTo(583f, 480f)
                close()
            }
        }.build()
        return _EvShadow!!
    }

@Suppress("ObjectPropertyName")
private var _EvShadow: ImageVector? = null
