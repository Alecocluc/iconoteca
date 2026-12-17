package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Drone: ImageVector
    get() {
        if (_Drone != null) {
            return _Drone!!
        }
        _Drone = ImageVector.Builder(
            name = "Drone",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 800f)
                quadTo(160f, 724f, 204.5f, 665f)
                quadTo(249f, 606f, 318f, 581f)
                lineTo(303f, 442f)
                lineTo(160f, 442f)
                lineTo(160f, 220f)
                lineTo(40f, 220f)
                lineTo(40f, 160f)
                lineTo(340f, 160f)
                lineTo(340f, 220f)
                lineTo(220f, 220f)
                lineTo(220f, 382f)
                lineTo(297f, 382f)
                lineTo(290f, 322f)
                lineTo(669f, 322f)
                lineTo(663f, 382f)
                lineTo(739f, 382f)
                lineTo(739f, 220f)
                lineTo(619f, 220f)
                lineTo(619f, 160f)
                lineTo(920f, 160f)
                lineTo(920f, 220f)
                lineTo(800f, 220f)
                lineTo(800f, 442f)
                lineTo(656f, 442f)
                lineTo(642f, 581f)
                quadTo(711f, 606f, 755.5f, 665f)
                quadTo(800f, 724f, 800f, 800f)
                lineTo(740f, 800f)
                quadTo(740f, 726f, 685f, 676f)
                quadTo(630f, 626f, 555f, 626f)
                lineTo(405f, 626f)
                quadTo(330f, 626f, 275f, 676f)
                quadTo(220f, 726f, 220f, 800f)
                lineTo(160f, 800f)
                close()
                moveTo(377f, 566f)
                lineTo(582f, 566f)
                lineTo(602f, 382f)
                lineTo(356f, 382f)
                lineTo(377f, 566f)
                close()
                moveTo(377f, 566f)
                lineTo(582f, 566f)
                lineTo(377f, 566f)
                close()
            }
        }.build()
        return _Drone!!
    }

@Suppress("ObjectPropertyName")
private var _Drone: ImageVector? = null
