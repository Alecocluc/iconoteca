package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HeartPlus: ImageVector
    get() {
        if (_HeartPlus != null) {
            return _HeartPlus!!
        }
        _HeartPlus = ImageVector.Builder(
            name = "HeartPlus",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(730f, 680f)
                lineTo(730f, 550f)
                lineTo(600f, 550f)
                lineTo(600f, 490f)
                lineTo(730f, 490f)
                lineTo(730f, 360f)
                lineTo(790f, 360f)
                lineTo(790f, 490f)
                lineTo(920f, 490f)
                lineTo(920f, 550f)
                lineTo(790f, 550f)
                lineTo(790f, 680f)
                lineTo(730f, 680f)
                close()
                moveTo(440f, 840f)
                lineTo(313f, 726f)
                quadTo(241f, 661f, 189.5f, 610f)
                quadTo(138f, 559f, 104.5f, 514f)
                quadTo(71f, 469f, 55.5f, 427f)
                quadTo(40f, 385f, 40f, 339f)
                quadTo(40f, 245f, 103f, 182.5f)
                quadTo(166f, 120f, 260f, 120f)
                quadTo(312f, 120f, 359f, 141.5f)
                quadTo(406f, 163f, 440f, 203f)
                quadTo(474f, 163f, 521f, 141.5f)
                quadTo(568f, 120f, 620f, 120f)
                quadTo(705f, 120f, 762.5f, 171.5f)
                quadTo(820f, 223f, 834f, 292f)
                quadTo(816f, 285f, 798f, 281.5f)
                quadTo(780f, 278f, 763f, 278f)
                quadTo(662f, 278f, 591f, 348.5f)
                quadTo(520f, 419f, 520f, 520f)
                quadTo(520f, 572f, 541f, 618.5f)
                quadTo(562f, 665f, 600f, 698f)
                quadTo(581f, 715f, 550.5f, 741.5f)
                quadTo(520f, 768f, 498f, 788f)
                lineTo(440f, 840f)
                close()
            }
        }.build()
        return _HeartPlus!!
    }

@Suppress("ObjectPropertyName")
private var _HeartPlus: ImageVector? = null
