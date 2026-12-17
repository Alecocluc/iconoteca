package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ImagesearchRoller: ImageVector
    get() {
        if (_ImagesearchRoller != null) {
            return _ImagesearchRoller!!
        }
        _ImagesearchRoller = ImageVector.Builder(
            name = "ImagesearchRoller",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(617f, 920f)
                lineTo(406f, 920f)
                lineTo(406f, 602f)
                lineTo(481f, 602f)
                lineTo(481f, 469f)
                lineTo(80f, 469f)
                lineTo(80f, 156f)
                lineTo(223f, 156f)
                lineTo(223f, 80f)
                lineTo(800f, 80f)
                lineTo(800f, 300f)
                lineTo(223f, 300f)
                lineTo(223f, 216f)
                lineTo(140f, 216f)
                lineTo(140f, 409f)
                lineTo(541f, 409f)
                lineTo(541f, 602f)
                lineTo(617f, 602f)
                lineTo(617f, 920f)
                close()
                moveTo(466f, 860f)
                lineTo(557f, 860f)
                lineTo(557f, 662f)
                lineTo(466f, 662f)
                lineTo(466f, 860f)
                close()
                moveTo(283f, 240f)
                lineTo(740f, 240f)
                lineTo(740f, 140f)
                lineTo(283f, 140f)
                lineTo(283f, 240f)
                close()
                moveTo(466f, 860f)
                lineTo(557f, 860f)
                lineTo(466f, 860f)
                close()
                moveTo(283f, 240f)
                lineTo(283f, 140f)
                lineTo(283f, 240f)
                close()
            }
        }.build()
        return _ImagesearchRoller!!
    }

@Suppress("ObjectPropertyName")
private var _ImagesearchRoller: ImageVector? = null
