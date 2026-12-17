package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.PanToolAlt: ImageVector
    get() {
        if (_PanToolAlt != null) {
            return _PanToolAlt!!
        }
        _PanToolAlt = ImageVector.Builder(
            name = "PanToolAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(346f, 839f)
                lineTo(59f, 487f)
                lineTo(125f, 416f)
                lineTo(280f, 523f)
                lineTo(280f, 80f)
                lineTo(340f, 80f)
                lineTo(340f, 638f)
                lineTo(157f, 511f)
                lineTo(376f, 779f)
                lineTo(780f, 779f)
                lineTo(780f, 379f)
                lineTo(840f, 379f)
                lineTo(840f, 839f)
                lineTo(346f, 839f)
                close()
                moveTo(447f, 519f)
                lineTo(447f, 220f)
                lineTo(507f, 220f)
                lineTo(507f, 519f)
                lineTo(447f, 519f)
                close()
                moveTo(614f, 519f)
                lineTo(614f, 280f)
                lineTo(674f, 280f)
                lineTo(674f, 519f)
                lineTo(614f, 519f)
                close()
                moveTo(575f, 624f)
                close()
            }
        }.build()
        return _PanToolAlt!!
    }

@Suppress("ObjectPropertyName")
private var _PanToolAlt: ImageVector? = null
