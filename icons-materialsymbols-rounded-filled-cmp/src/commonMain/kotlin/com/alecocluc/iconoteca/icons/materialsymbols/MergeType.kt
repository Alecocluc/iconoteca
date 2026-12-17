package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MergeType: ImageVector
    get() {
        if (_MergeType != null) {
            return _MergeType!!
        }
        _MergeType = ImageVector.Builder(
            name = "MergeType",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(681.5f, 787.5f)
                quadTo(669f, 788f, 660f, 779f)
                lineTo(463f, 582f)
                quadTo(455f, 574f, 450.5f, 562.5f)
                quadTo(446f, 551f, 446f, 539f)
                lineTo(446f, 236f)
                lineTo(345f, 337f)
                quadTo(336f, 346f, 323.5f, 346f)
                quadTo(311f, 346f, 302f, 337f)
                quadTo(293f, 328f, 293f, 315.5f)
                quadTo(293f, 303f, 302f, 294f)
                lineTo(454f, 141f)
                quadTo(459f, 136f, 464.5f, 134f)
                quadTo(470f, 132f, 476f, 132f)
                quadTo(482f, 132f, 487f, 134f)
                quadTo(492f, 136f, 497f, 141f)
                lineTo(649f, 293f)
                quadTo(658f, 302f, 658f, 314.5f)
                quadTo(658f, 327f, 649f, 336f)
                quadTo(640f, 345f, 627.5f, 345.5f)
                quadTo(615f, 346f, 606f, 337f)
                lineTo(506f, 236f)
                lineTo(506f, 539f)
                lineTo(703f, 736f)
                quadTo(712f, 745f, 712f, 757f)
                quadTo(712f, 769f, 703f, 778f)
                quadTo(694f, 787f, 681.5f, 787.5f)
                close()
                moveTo(251f, 778f)
                quadTo(242f, 769f, 242f, 757f)
                quadTo(242f, 745f, 251f, 736f)
                lineTo(370f, 616f)
                quadTo(379f, 607f, 391.5f, 607f)
                quadTo(404f, 607f, 413f, 616f)
                quadTo(422f, 625f, 422f, 637.5f)
                quadTo(422f, 650f, 413f, 659f)
                lineTo(294f, 778f)
                quadTo(285f, 787f, 272.5f, 787f)
                quadTo(260f, 787f, 251f, 778f)
                close()
            }
        }.build()
        return _MergeType!!
    }

@Suppress("ObjectPropertyName")
private var _MergeType: ImageVector? = null
