package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DragClick: ImageVector
    get() {
        if (_DragClick != null) {
            return _DragClick!!
        }
        _DragClick = ImageVector.Builder(
            name = "DragClick",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 720f)
                quadTo(383f, 720f, 314f, 654f)
                quadTo(245f, 588f, 240f, 491f)
                lineTo(303f, 511f)
                quadTo(314f, 575f, 363f, 617.5f)
                quadTo(412f, 660f, 480f, 660f)
                quadTo(555f, 660f, 607.5f, 607.5f)
                quadTo(660f, 555f, 660f, 480f)
                quadTo(660f, 413f, 617.5f, 363.5f)
                quadTo(575f, 314f, 511f, 303f)
                lineTo(492f, 240f)
                quadTo(588f, 245f, 654f, 314f)
                quadTo(720f, 383f, 720f, 480f)
                quadTo(720f, 580f, 650f, 650f)
                quadTo(580f, 720f, 480f, 720f)
                close()
                moveTo(324f, 848.5f)
                quadTo(251f, 817f, 197f, 763f)
                quadTo(143f, 709f, 111.5f, 636f)
                quadTo(80f, 563f, 80f, 480f)
                quadTo(80f, 471f, 80.5f, 462f)
                quadTo(81f, 453f, 82f, 444f)
                lineTo(140f, 462f)
                lineTo(140f, 480f)
                quadTo(140f, 622f, 239f, 721f)
                quadTo(338f, 820f, 480f, 820f)
                quadTo(622f, 820f, 721f, 721f)
                quadTo(820f, 622f, 820f, 480f)
                quadTo(820f, 338f, 721f, 239f)
                quadTo(622f, 140f, 480f, 140f)
                lineTo(462f, 140f)
                lineTo(444f, 82f)
                quadTo(453f, 81f, 462f, 80.5f)
                quadTo(471f, 80f, 480f, 80f)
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
                moveTo(421f, 500f)
                lineTo(250f, 329f)
                lineTo(200f, 480f)
                lineTo(80f, 80f)
                lineTo(480f, 200f)
                lineTo(329f, 250f)
                lineTo(500f, 421f)
                lineTo(421f, 500f)
                close()
            }
        }.build()
        return _DragClick!!
    }

@Suppress("ObjectPropertyName")
private var _DragClick: ImageVector? = null
