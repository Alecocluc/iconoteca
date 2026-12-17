package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.GardenCart: ImageVector
    get() {
        if (_GardenCart != null) {
            return _GardenCart!!
        }
        _GardenCart = ImageVector.Builder(
            name = "GardenCart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(282f, 840f)
                quadTo(248f, 840f, 224f, 816f)
                quadTo(200f, 792f, 200f, 757f)
                lineTo(200f, 376f)
                lineTo(119f, 180f)
                lineTo(40f, 180f)
                lineTo(40f, 120f)
                lineTo(159f, 120f)
                lineTo(226f, 280f)
                lineTo(854f, 280f)
                quadTo(871f, 280f, 880f, 294.5f)
                quadTo(889f, 309f, 881f, 324f)
                lineTo(756f, 570f)
                quadTo(807f, 576f, 841f, 614f)
                quadTo(875f, 652f, 875f, 704f)
                quadTo(875f, 760f, 836f, 799.5f)
                quadTo(797f, 839f, 741f, 839f)
                quadTo(684f, 839f, 645f, 799.5f)
                quadTo(606f, 760f, 606f, 704f)
                quadTo(606f, 684f, 611.5f, 665f)
                quadTo(617f, 646f, 628f, 630f)
                lineTo(475f, 617f)
                lineTo(351f, 802f)
                quadTo(340f, 819f, 321.5f, 829.5f)
                quadTo(303f, 840f, 282f, 840f)
                close()
                moveTo(686f, 576f)
                lineTo(806f, 340f)
                lineTo(250f, 340f)
                lineTo(312f, 488f)
                quadTo(323f, 514f, 344f, 530f)
                quadTo(365f, 546f, 394f, 549f)
                lineTo(686f, 576f)
                close()
                moveTo(283f, 779f)
                quadTo(285f, 779f, 301f, 769f)
                lineTo(407f, 611f)
                quadTo(366f, 607f, 328.5f, 591f)
                quadTo(291f, 575f, 273f, 535f)
                lineTo(260f, 507f)
                lineTo(260f, 758f)
                quadTo(260f, 767f, 267.5f, 773f)
                quadTo(275f, 779f, 283f, 779f)
                close()
                moveTo(740f, 775f)
                quadTo(772f, 775f, 793.5f, 753f)
                quadTo(815f, 731f, 815f, 700f)
                quadTo(815f, 668f, 793.5f, 646.5f)
                quadTo(772f, 625f, 740f, 625f)
                quadTo(709f, 625f, 687f, 646.5f)
                quadTo(665f, 668f, 665f, 700f)
                quadTo(665f, 731f, 687f, 753f)
                quadTo(709f, 775f, 740f, 775f)
                close()
                moveTo(686f, 576f)
                lineTo(394f, 549f)
                lineTo(686f, 576f)
                close()
            }
        }.build()
        return _GardenCart!!
    }

@Suppress("ObjectPropertyName")
private var _GardenCart: ImageVector? = null
