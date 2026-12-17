package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.FrontHand: ImageVector
    get() {
        if (_FrontHand != null) {
            return _FrontHand!!
        }
        _FrontHand = ImageVector.Builder(
            name = "FrontHand",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(493f, 470f)
                lineTo(493f, 40f)
                lineTo(553f, 40f)
                lineTo(553f, 470f)
                lineTo(493f, 470f)
                close()
                moveTo(326f, 470f)
                lineTo(326f, 80f)
                lineTo(386f, 80f)
                lineTo(386f, 470f)
                lineTo(326f, 470f)
                close()
                moveTo(495.06f, 920f)
                quadTo(355.12f, 920f, 257.56f, 823f)
                quadTo(160f, 726f, 160f, 586f)
                lineTo(160f, 160f)
                lineTo(220f, 160f)
                lineTo(220f, 586f)
                quadTo(220f, 700.87f, 299.8f, 780.43f)
                quadTo(379.59f, 860f, 494.8f, 860f)
                quadTo(610f, 860f, 691f, 779.5f)
                quadTo(772f, 699f, 780f, 584f)
                lineTo(780f, 430f)
                lineTo(770f, 430f)
                quadTo(748.75f, 430f, 734.38f, 444.37f)
                quadTo(720f, 458.75f, 720f, 480f)
                lineTo(720f, 630f)
                lineTo(610f, 630f)
                quadTo(572f, 630f, 546f, 656f)
                quadTo(520f, 682f, 520f, 720f)
                lineTo(520f, 750f)
                lineTo(460f, 750f)
                lineTo(460f, 720f)
                quadTo(460f, 657f, 503.5f, 613.5f)
                quadTo(547f, 570f, 610f, 570f)
                lineTo(660f, 570f)
                lineTo(660f, 120f)
                lineTo(720f, 120f)
                lineTo(720f, 382f)
                quadTo(731f, 376f, 744f, 373f)
                quadTo(757f, 370f, 770f, 370f)
                lineTo(840f, 370f)
                lineTo(840f, 584f)
                quadTo(832f, 725f, 733.5f, 822.5f)
                quadTo(635f, 920f, 495.06f, 920f)
                close()
                moveTo(530f, 615f)
                close()
            }
        }.build()
        return _FrontHand!!
    }

@Suppress("ObjectPropertyName")
private var _FrontHand: ImageVector? = null
