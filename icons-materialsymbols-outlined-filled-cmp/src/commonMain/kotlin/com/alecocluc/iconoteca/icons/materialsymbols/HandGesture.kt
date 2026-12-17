package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HandGesture: ImageVector
    get() {
        if (_HandGesture != null) {
            return _HandGesture!!
        }
        _HandGesture = ImageVector.Builder(
            name = "HandGesture",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 920f)
                quadTo(157f, 920f, 98.5f, 861.5f)
                quadTo(40f, 803f, 40f, 720f)
                lineTo(90f, 720f)
                quadTo(90f, 783f, 133.5f, 826.5f)
                quadTo(177f, 870f, 240f, 870f)
                lineTo(240f, 920f)
                close()
                moveTo(402f, 920f)
                quadTo(375f, 920f, 350.5f, 907.5f)
                quadTo(326f, 895f, 311f, 872f)
                lineTo(54f, 492f)
                lineTo(74f, 476f)
                quadTo(91f, 461f, 113.5f, 457f)
                quadTo(136f, 453f, 158f, 470f)
                lineTo(280f, 563f)
                lineTo(280f, 150f)
                quadTo(280f, 137f, 288.5f, 128.5f)
                quadTo(297f, 120f, 310f, 120f)
                quadTo(323f, 120f, 331.5f, 128.5f)
                quadTo(340f, 137f, 340f, 150f)
                lineTo(340f, 480f)
                lineTo(447f, 480f)
                lineTo(447f, 70f)
                quadTo(447f, 57f, 455.5f, 48.5f)
                quadTo(464f, 40f, 477f, 40f)
                quadTo(490f, 40f, 498.5f, 48.5f)
                quadTo(507f, 57f, 507f, 70f)
                lineTo(507f, 480f)
                lineTo(614f, 480f)
                lineTo(614f, 110f)
                quadTo(614f, 97f, 622.5f, 88.5f)
                quadTo(631f, 80f, 644f, 80f)
                quadTo(657f, 80f, 665.5f, 88.5f)
                quadTo(674f, 97f, 674f, 110f)
                lineTo(674f, 480f)
                lineTo(780f, 480f)
                lineTo(780f, 190f)
                quadTo(780f, 177f, 788.5f, 168.5f)
                quadTo(797f, 160f, 810f, 160f)
                quadTo(823f, 160f, 831.5f, 168.5f)
                quadTo(840f, 177f, 840f, 190f)
                lineTo(840f, 770f)
                quadTo(840f, 833f, 796.5f, 876.5f)
                quadTo(753f, 920f, 690f, 920f)
                lineTo(402f, 920f)
                close()
                moveTo(890f, 201f)
                quadTo(890f, 147f, 851.5f, 108.5f)
                quadTo(813f, 70f, 759f, 70f)
                lineTo(759f, 20f)
                quadTo(834f, 20f, 887f, 73f)
                quadTo(940f, 126f, 940f, 201f)
                lineTo(890f, 201f)
                close()
            }
        }.build()
        return _HandGesture!!
    }

@Suppress("ObjectPropertyName")
private var _HandGesture: ImageVector? = null
