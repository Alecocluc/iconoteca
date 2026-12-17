package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.DoNotTouch: ImageVector
    get() {
        if (_DoNotTouch != null) {
            return _DoNotTouch!!
        }
        _DoNotTouch = ImageVector.Builder(
            name = "DoNotTouch",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(840f, 754f)
                lineTo(780f, 694f)
                lineTo(780f, 160f)
                lineTo(840f, 160f)
                lineTo(840f, 754f)
                close()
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
                moveTo(674f, 480f)
                lineTo(614f, 480f)
                lineTo(614f, 80f)
                lineTo(674f, 80f)
                lineTo(674f, 480f)
                close()
                moveTo(375f, 860f)
                lineTo(774f, 860f)
                lineTo(340f, 426f)
                lineTo(340f, 678f)
                lineTo(166f, 550f)
                lineTo(375f, 860f)
                close()
                moveTo(344f, 920f)
                lineTo(54f, 492f)
                lineTo(116f, 439f)
                lineTo(280f, 563f)
                lineTo(280f, 366f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(916f, 916f)
                lineTo(873f, 959f)
                lineTo(834f, 920f)
                lineTo(344f, 920f)
                close()
                moveTo(566f, 480f)
                close()
                moveTo(557f, 643f)
                close()
            }
        }.build()
        return _DoNotTouch!!
    }

@Suppress("ObjectPropertyName")
private var _DoNotTouch: ImageVector? = null
