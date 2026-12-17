package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.HandGesture: ImageVector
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
                moveTo(870f, 181f)
                quadTo(870f, 137f, 845f, 103.5f)
                quadTo(820f, 70f, 779f, 70f)
                lineTo(779f, 20f)
                quadTo(841f, 20f, 880.5f, 68f)
                quadTo(920f, 116f, 920f, 181f)
                lineTo(870f, 181f)
                close()
                moveTo(220f, 920f)
                quadTo(145f, 920f, 92.5f, 867.35f)
                quadTo(40f, 814.7f, 40f, 740f)
                lineTo(90f, 740f)
                quadTo(90f, 794f, 128.07f, 832f)
                quadTo(166.14f, 870f, 220f, 870f)
                lineTo(220f, 920f)
                close()
                moveTo(344f, 920f)
                lineTo(54f, 492f)
                lineTo(116f, 439f)
                lineTo(280f, 563f)
                lineTo(280f, 120f)
                lineTo(340f, 120f)
                lineTo(340f, 678f)
                lineTo(166f, 550f)
                lineTo(375f, 860f)
                lineTo(780f, 860f)
                lineTo(780f, 160f)
                lineTo(840f, 160f)
                lineTo(840f, 920f)
                lineTo(344f, 920f)
                close()
                moveTo(447f, 480f)
                lineTo(447f, 40f)
                lineTo(507f, 40f)
                lineTo(507f, 480f)
                lineTo(447f, 480f)
                close()
                moveTo(614f, 480f)
                lineTo(614f, 80f)
                lineTo(674f, 80f)
                lineTo(674f, 480f)
                lineTo(614f, 480f)
                close()
                moveTo(507f, 670f)
                close()
            }
        }.build()
        return _HandGesture!!
    }

@Suppress("ObjectPropertyName")
private var _HandGesture: ImageVector? = null
