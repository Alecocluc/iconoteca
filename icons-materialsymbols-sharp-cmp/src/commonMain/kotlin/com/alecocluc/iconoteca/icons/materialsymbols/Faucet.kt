package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Faucet: ImageVector
    get() {
        if (_Faucet != null) {
            return _Faucet!!
        }
        _Faucet = ImageVector.Builder(
            name = "Faucet",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 590f)
                lineTo(80f, 530f)
                lineTo(280f, 530f)
                lineTo(280f, 460f)
                lineTo(160f, 460f)
                lineTo(160f, 400f)
                lineTo(340f, 400f)
                lineTo(340f, 530f)
                lineTo(450f, 530f)
                lineTo(450f, 234f)
                quadTo(450f, 170f, 495.5f, 125f)
                quadTo(541f, 80f, 605f, 80f)
                quadTo(649f, 80f, 685f, 102.5f)
                quadTo(721f, 125f, 741f, 164f)
                lineTo(783f, 248f)
                lineTo(728f, 275f)
                lineTo(687f, 192f)
                quadTo(675f, 169f, 652.5f, 154.5f)
                quadTo(630f, 140f, 604f, 140f)
                quadTo(565f, 140f, 537.5f, 167.5f)
                quadTo(510f, 195f, 510f, 234f)
                lineTo(510f, 530f)
                lineTo(620f, 530f)
                lineTo(620f, 400f)
                lineTo(800f, 400f)
                lineTo(800f, 460f)
                lineTo(680f, 460f)
                lineTo(680f, 530f)
                lineTo(880f, 530f)
                lineTo(880f, 590f)
                lineTo(80f, 590f)
                close()
                moveTo(160f, 840f)
                lineTo(160f, 590f)
                lineTo(220f, 590f)
                lineTo(220f, 780f)
                lineTo(740f, 780f)
                lineTo(740f, 590f)
                lineTo(800f, 590f)
                lineTo(800f, 840f)
                lineTo(160f, 840f)
                close()
            }
        }.build()
        return _Faucet!!
    }

@Suppress("ObjectPropertyName")
private var _Faucet: ImageVector? = null
