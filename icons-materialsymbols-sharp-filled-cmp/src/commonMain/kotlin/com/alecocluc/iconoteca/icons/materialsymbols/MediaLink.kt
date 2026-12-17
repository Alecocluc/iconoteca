package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.MediaLink: ImageVector
    get() {
        if (_MediaLink != null) {
            return _MediaLink!!
        }
        _MediaLink = ImageVector.Builder(
            name = "MediaLink",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(314f, 757f)
                lineTo(446f, 675f)
                lineTo(314f, 593f)
                lineTo(314f, 757f)
                close()
                moveTo(530f, 285f)
                lineTo(670f, 285f)
                lineTo(670f, 245f)
                lineTo(530f, 245f)
                lineTo(530f, 285f)
                close()
                moveTo(40f, 920f)
                lineTo(40f, 430f)
                lineTo(680f, 430f)
                lineTo(680f, 920f)
                lineTo(40f, 920f)
                close()
                moveTo(740f, 550f)
                lineTo(740f, 370f)
                lineTo(713f, 370f)
                quadTo(747f, 359f, 768.5f, 330.5f)
                quadTo(790f, 302f, 790f, 265f)
                quadTo(790f, 219.17f, 757.92f, 187.08f)
                quadTo(725.83f, 155f, 680f, 155f)
                lineTo(640f, 155f)
                lineTo(640f, 195f)
                lineTo(680f, 195f)
                quadTo(709.17f, 195f, 729.58f, 215.38f)
                quadTo(750f, 235.76f, 750f, 264.88f)
                quadTo(750f, 294f, 729.58f, 314.5f)
                quadTo(709.17f, 335f, 680f, 335f)
                lineTo(640f, 335f)
                lineTo(640f, 370f)
                lineTo(560f, 370f)
                lineTo(560f, 335f)
                lineTo(520f, 335f)
                quadTo(490.83f, 335f, 470.42f, 314.62f)
                quadTo(450f, 294.24f, 450f, 265.12f)
                quadTo(450f, 236f, 470.42f, 215.5f)
                quadTo(490.83f, 195f, 520f, 195f)
                lineTo(560f, 195f)
                lineTo(560f, 155f)
                lineTo(520f, 155f)
                quadTo(474.17f, 155f, 442.08f, 187.08f)
                quadTo(410f, 219.17f, 410f, 265f)
                quadTo(410f, 302f, 431.5f, 330.5f)
                quadTo(453f, 359f, 487f, 370f)
                lineTo(280f, 370f)
                lineTo(280f, 40f)
                lineTo(920f, 40f)
                lineTo(920f, 550f)
                lineTo(740f, 550f)
                close()
            }
        }.build()
        return _MediaLink!!
    }

@Suppress("ObjectPropertyName")
private var _MediaLink: ImageVector? = null
