package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Flip: ImageVector
    get() {
        if (_Flip != null) {
            return _Flip!!
        }
        _Flip = ImageVector.Builder(
            name = "Flip",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(615f, 180f)
                lineTo(615f, 120f)
                lineTo(675f, 120f)
                lineTo(675f, 180f)
                lineTo(615f, 180f)
                close()
                moveTo(615f, 840f)
                lineTo(615f, 780f)
                lineTo(675f, 780f)
                lineTo(675f, 840f)
                lineTo(615f, 840f)
                close()
                moveTo(780f, 180f)
                lineTo(780f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 180f)
                lineTo(780f, 180f)
                close()
                moveTo(780f, 840f)
                lineTo(780f, 780f)
                lineTo(840f, 780f)
                lineTo(840f, 840f)
                lineTo(780f, 840f)
                close()
                moveTo(780f, 675f)
                lineTo(780f, 615f)
                lineTo(840f, 615f)
                lineTo(840f, 675f)
                lineTo(780f, 675f)
                close()
                moveTo(780f, 510f)
                lineTo(780f, 450f)
                lineTo(840f, 450f)
                lineTo(840f, 510f)
                lineTo(780f, 510f)
                close()
                moveTo(780f, 345f)
                lineTo(780f, 285f)
                lineTo(840f, 285f)
                lineTo(840f, 345f)
                lineTo(780f, 345f)
                close()
                moveTo(349f, 840f)
                lineTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(349f, 120f)
                lineTo(349f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(349f, 780f)
                lineTo(349f, 840f)
                close()
                moveTo(452f, 920f)
                lineTo(452f, 40f)
                lineTo(512f, 40f)
                lineTo(512f, 920f)
                lineTo(452f, 920f)
                close()
            }
        }.build()
        return _Flip!!
    }

@Suppress("ObjectPropertyName")
private var _Flip: ImageVector? = null
