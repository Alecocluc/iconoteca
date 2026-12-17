package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AccountCircleOff: ImageVector
    get() {
        if (_AccountCircleOff != null) {
            return _AccountCircleOff!!
        }
        _AccountCircleOff = ImageVector.Builder(
            name = "AccountCircleOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 820f)
                quadTo(532f, 820f, 581.5f, 805f)
                quadTo(631f, 790f, 675f, 761f)
                lineTo(543f, 629f)
                quadTo(527f, 627f, 511.5f, 625.5f)
                quadTo(496f, 624f, 480f, 624f)
                quadTo(411f, 624f, 346f, 646f)
                quadTo(281f, 668f, 222f, 705f)
                quadTo(282f, 759f, 338.5f, 789.5f)
                quadTo(395f, 820f, 480f, 820f)
                close()
                moveTo(833f, 919f)
                lineTo(717f, 803f)
                quadTo(666f, 841f, 605.5f, 860.5f)
                quadTo(545f, 880f, 480f, 880f)
                quadTo(397f, 880f, 324f, 848.5f)
                quadTo(251f, 817f, 197f, 763f)
                quadTo(143f, 709f, 111.5f, 636f)
                quadTo(80f, 563f, 80f, 480f)
                quadTo(80f, 416f, 99.5f, 356f)
                quadTo(119f, 296f, 157f, 244f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(876f, 876f)
                lineTo(833f, 919f)
                close()
                moveTo(802f, 717f)
                lineTo(566f, 481f)
                quadTo(590f, 461f, 603.5f, 433f)
                quadTo(617f, 405f, 617f, 373f)
                quadTo(617f, 316f, 577f, 276f)
                quadTo(537f, 236f, 480f, 236f)
                quadTo(448f, 236f, 420f, 249.5f)
                quadTo(392f, 263f, 372f, 287f)
                lineTo(243f, 158f)
                quadTo(295f, 120f, 355.5f, 100f)
                quadTo(416f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 544f, 860f, 604.5f)
                quadTo(840f, 665f, 802f, 717f)
                close()
            }
        }.build()
        return _AccountCircleOff!!
    }

@Suppress("ObjectPropertyName")
private var _AccountCircleOff: ImageVector? = null
