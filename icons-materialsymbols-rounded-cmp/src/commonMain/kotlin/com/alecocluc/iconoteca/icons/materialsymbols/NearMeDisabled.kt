package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.NearMeDisabled: ImageVector
    get() {
        if (_NearMeDisabled != null) {
            return _NearMeDisabled!!
        }
        _NearMeDisabled = ImageVector.Builder(
            name = "NearMeDisabled",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(520f, 823f)
                lineTo(413f, 547f)
                lineTo(137f, 440f)
                quadTo(127f, 436f, 122.5f, 428f)
                quadTo(118f, 420f, 118f, 411f)
                quadTo(118f, 402f, 122.5f, 395f)
                quadTo(127f, 388f, 137f, 384f)
                lineTo(337f, 309f)
                lineTo(139f, 111f)
                quadTo(130f, 102f, 130f, 89.5f)
                quadTo(130f, 77f, 139f, 68f)
                quadTo(148f, 59f, 160.5f, 59f)
                quadTo(173f, 59f, 182f, 68f)
                lineTo(892f, 778f)
                quadTo(901f, 787f, 901f, 799f)
                quadTo(901f, 811f, 892f, 820f)
                quadTo(883f, 829f, 870.5f, 829f)
                quadTo(858f, 829f, 849f, 820f)
                lineTo(651f, 623f)
                lineTo(576f, 823f)
                quadTo(572f, 833f, 565f, 837.5f)
                quadTo(558f, 842f, 549f, 842f)
                quadTo(540f, 842f, 532f, 837.5f)
                quadTo(524f, 833f, 520f, 823f)
                close()
                moveTo(818.5f, 164.5f)
                quadTo(821f, 173f, 817f, 182f)
                lineTo(715f, 453f)
                quadTo(709f, 469f, 692.5f, 472.5f)
                quadTo(676f, 476f, 664f, 464f)
                quadTo(657f, 457f, 655.5f, 448f)
                quadTo(654f, 439f, 657f, 431f)
                lineTo(737f, 223f)
                lineTo(529f, 303f)
                quadTo(521f, 306f, 512f, 304.5f)
                quadTo(503f, 303f, 496f, 296f)
                quadTo(484f, 284f, 487.5f, 267.5f)
                quadTo(491f, 251f, 507f, 245f)
                lineTo(778f, 143f)
                quadTo(787f, 139f, 795.5f, 141.5f)
                quadTo(804f, 144f, 810f, 150f)
                quadTo(816f, 156f, 818.5f, 164.5f)
                close()
                moveTo(545f, 726f)
                lineTo(603f, 575f)
                lineTo(385f, 357f)
                lineTo(235f, 415f)
                lineTo(459f, 501f)
                lineTo(545f, 726f)
                close()
                moveTo(580f, 380f)
                close()
                moveTo(494f, 466f)
                close()
            }
        }.build()
        return _NearMeDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _NearMeDisabled: ImageVector? = null
