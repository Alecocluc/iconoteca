package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.LaptopMac: ImageVector
    get() {
        if (_LaptopMac != null) {
            return _LaptopMac!!
        }
        _LaptopMac = ImageVector.Builder(
            name = "LaptopMac",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 800f)
                lineTo(0f, 740f)
                lineTo(111f, 740f)
                lineTo(81f, 710f)
                lineTo(81f, 120f)
                lineTo(879f, 120f)
                lineTo(879f, 710f)
                lineTo(849f, 740f)
                lineTo(960f, 740f)
                lineTo(960f, 800f)
                lineTo(0f, 800f)
                close()
                moveTo(504f, 768f)
                quadTo(514f, 758f, 514f, 744f)
                quadTo(514f, 730f, 504f, 720f)
                quadTo(494f, 710f, 480f, 710f)
                quadTo(466f, 710f, 456f, 720f)
                quadTo(446f, 730f, 446f, 744f)
                quadTo(446f, 758f, 456f, 768f)
                quadTo(466f, 778f, 480f, 778f)
                quadTo(494f, 778f, 504f, 768f)
                close()
                moveTo(141f, 680f)
                lineTo(819f, 680f)
                lineTo(819f, 180f)
                lineTo(141f, 180f)
                lineTo(141f, 680f)
                close()
                moveTo(141f, 680f)
                lineTo(141f, 180f)
                lineTo(141f, 680f)
                close()
            }
        }.build()
        return _LaptopMac!!
    }

@Suppress("ObjectPropertyName")
private var _LaptopMac: ImageVector? = null
