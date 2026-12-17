package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.PanTool: ImageVector
    get() {
        if (_PanTool != null) {
            return _PanTool!!
        }
        _PanTool = ImageVector.Builder(
            name = "PanTool",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
        return _PanTool!!
    }

@Suppress("ObjectPropertyName")
private var _PanTool: ImageVector? = null
