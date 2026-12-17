package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.LaptopMac: ImageVector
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
                moveTo(57f, 800f)
                quadTo(33.49f, 800f, 16.74f, 782.37f)
                quadTo(0f, 764.75f, 0f, 740f)
                lineTo(141f, 740f)
                quadTo(117f, 740f, 99f, 722f)
                quadTo(81f, 704f, 81f, 680f)
                lineTo(81f, 180f)
                quadTo(81f, 156f, 99f, 138f)
                quadTo(117f, 120f, 141f, 120f)
                lineTo(819f, 120f)
                quadTo(843f, 120f, 861f, 138f)
                quadTo(879f, 156f, 879f, 180f)
                lineTo(879f, 680f)
                quadTo(879f, 704f, 861f, 722f)
                quadTo(843f, 740f, 819f, 740f)
                lineTo(960f, 740f)
                quadTo(960f, 765f, 942.38f, 782.5f)
                quadTo(924.75f, 800f, 900f, 800f)
                lineTo(57f, 800f)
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
