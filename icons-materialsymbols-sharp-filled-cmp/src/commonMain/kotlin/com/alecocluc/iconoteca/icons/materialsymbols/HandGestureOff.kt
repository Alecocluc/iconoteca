package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.HandGestureOff: ImageVector
    get() {
        if (_HandGestureOff != null) {
            return _HandGestureOff!!
        }
        _HandGestureOff = ImageVector.Builder(
            name = "HandGestureOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(340f, 255f)
                lineTo(280f, 195f)
                lineTo(280f, 120f)
                lineTo(340f, 120f)
                lineTo(340f, 255f)
                close()
                moveTo(507f, 421f)
                lineTo(447f, 362f)
                lineTo(447f, 40f)
                lineTo(507f, 40f)
                lineTo(507f, 421f)
                close()
                moveTo(690f, 920f)
                lineTo(412f, 920f)
                quadTo(385f, 920f, 362f, 906f)
                quadTo(339f, 892f, 321f, 872f)
                lineTo(66f, 592f)
                lineTo(134f, 518f)
                lineTo(280f, 603f)
                lineTo(280f, 366f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(876f, 876f)
                lineTo(833f, 919f)
                lineTo(793f, 879f)
                quadTo(773f, 898f, 746.5f, 909f)
                quadTo(720f, 920f, 690f, 920f)
                close()
                moveTo(890f, 201f)
                quadTo(890f, 147f, 851.5f, 108.5f)
                quadTo(813f, 70f, 759f, 70f)
                lineTo(759f, 20f)
                quadTo(834f, 20f, 887f, 73f)
                quadTo(940f, 126f, 940f, 201f)
                lineTo(890f, 201f)
                close()
                moveTo(240f, 920f)
                quadTo(157f, 920f, 98.5f, 861.5f)
                quadTo(40f, 803f, 40f, 720f)
                lineTo(90f, 720f)
                quadTo(90f, 783f, 133.5f, 826.5f)
                quadTo(177f, 870f, 240f, 870f)
                lineTo(240f, 920f)
                close()
                moveTo(840f, 754f)
                lineTo(566f, 480f)
                lineTo(614f, 480f)
                lineTo(614f, 80f)
                lineTo(674f, 80f)
                lineTo(674f, 480f)
                lineTo(780f, 480f)
                lineTo(780f, 160f)
                lineTo(840f, 160f)
                lineTo(840f, 754f)
                close()
            }
        }.build()
        return _HandGestureOff!!
    }

@Suppress("ObjectPropertyName")
private var _HandGestureOff: ImageVector? = null
