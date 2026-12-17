package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.GameButtonR1: ImageVector
    get() {
        if (_GameButtonR1 != null) {
            return _GameButtonR1!!
        }
        _GameButtonR1 = ImageVector.Builder(
            name = "GameButtonR1",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(880f, 160f)
                lineTo(880f, 646f)
                quadTo(880f, 710f, 835.5f, 755f)
                quadTo(791f, 800f, 727f, 800f)
                lineTo(233f, 800f)
                quadTo(169f, 800f, 124.5f, 755f)
                quadTo(80f, 710f, 80f, 646f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                close()
                moveTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 646f)
                quadTo(140f, 685f, 167.5f, 712.5f)
                quadTo(195f, 740f, 233f, 740f)
                lineTo(727f, 740f)
                quadTo(765f, 740f, 792.5f, 712.5f)
                quadTo(820f, 685f, 820f, 646f)
                lineTo(820f, 220f)
                close()
                moveTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(820f, 220f)
                close()
                moveTo(622f, 621f)
                lineTo(670f, 621f)
                lineTo(670f, 339f)
                lineTo(630f, 339f)
                lineTo(539f, 411f)
                lineTo(564f, 444f)
                lineTo(622f, 397f)
                lineTo(622f, 621f)
                close()
                moveTo(291f, 622f)
                lineTo(341f, 622f)
                lineTo(341f, 513f)
                lineTo(384f, 513f)
                lineTo(448f, 622f)
                lineTo(506f, 622f)
                lineTo(429f, 498f)
                quadTo(455f, 487f, 468f, 469f)
                quadTo(481f, 451f, 481f, 425f)
                quadTo(481f, 384f, 455f, 362.5f)
                quadTo(429f, 341f, 378f, 341f)
                lineTo(291f, 341f)
                lineTo(291f, 622f)
                close()
                moveTo(341f, 469f)
                lineTo(341f, 386f)
                lineTo(376f, 386f)
                quadTo(402f, 386f, 416f, 397f)
                quadTo(430f, 408f, 430f, 428f)
                quadTo(430f, 448f, 415f, 458.5f)
                quadTo(400f, 469f, 371f, 469f)
                lineTo(341f, 469f)
                close()
            }
        }.build()
        return _GameButtonR1!!
    }

@Suppress("ObjectPropertyName")
private var _GameButtonR1: ImageVector? = null
