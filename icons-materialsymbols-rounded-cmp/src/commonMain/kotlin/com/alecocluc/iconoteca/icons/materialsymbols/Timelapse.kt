package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Timelapse: ImageVector
    get() {
        if (_Timelapse != null) {
            return _Timelapse!!
        }
        _Timelapse = ImageVector.Builder(
            name = "Timelapse",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 760f)
                quadTo(597f, 760f, 678.5f, 678.5f)
                quadTo(760f, 597f, 760f, 480f)
                quadTo(760f, 373f, 689.5f, 293.5f)
                quadTo(619f, 214f, 513f, 203f)
                quadTo(499f, 201f, 489.5f, 210f)
                quadTo(480f, 219f, 480f, 233f)
                lineTo(480f, 480f)
                lineTo(311f, 657f)
                quadTo(302f, 667f, 302.5f, 680f)
                quadTo(303f, 693f, 313f, 701f)
                quadTo(348f, 730f, 391f, 745f)
                quadTo(434f, 760f, 480f, 760f)
                close()
                moveTo(480f, 880f)
                quadTo(398f, 880f, 325f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635f)
                quadTo(80f, 562f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 325f, 111.5f)
                quadTo(398f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 562f, 848.5f, 635f)
                quadTo(817f, 708f, 763f, 762.5f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
                moveTo(480f, 820f)
                quadTo(622f, 820f, 721f, 720.5f)
                quadTo(820f, 621f, 820f, 480f)
                quadTo(820f, 338f, 721f, 239f)
                quadTo(622f, 140f, 480f, 140f)
                quadTo(339f, 140f, 239.5f, 239f)
                quadTo(140f, 338f, 140f, 480f)
                quadTo(140f, 621f, 239.5f, 720.5f)
                quadTo(339f, 820f, 480f, 820f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _Timelapse!!
    }

@Suppress("ObjectPropertyName")
private var _Timelapse: ImageVector? = null
