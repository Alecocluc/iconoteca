package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.HandGesture: ImageVector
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
                moveTo(344f, 920f)
                lineTo(54f, 492f)
                lineTo(116f, 439f)
                lineTo(280f, 563f)
                lineTo(280f, 120f)
                lineTo(340f, 120f)
                lineTo(340f, 480f)
                lineTo(447f, 480f)
                lineTo(447f, 40f)
                lineTo(507f, 40f)
                lineTo(507f, 480f)
                lineTo(614f, 480f)
                lineTo(614f, 80f)
                lineTo(674f, 80f)
                lineTo(674f, 480f)
                lineTo(780f, 480f)
                lineTo(780f, 160f)
                lineTo(840f, 160f)
                lineTo(840f, 920f)
                lineTo(344f, 920f)
                close()
            }
        }.build()
        return _HandGesture!!
    }

@Suppress("ObjectPropertyName")
private var _HandGesture: ImageVector? = null
