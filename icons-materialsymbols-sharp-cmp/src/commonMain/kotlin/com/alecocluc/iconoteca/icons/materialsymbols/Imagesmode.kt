package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Imagesmode: ImageVector
    get() {
        if (_Imagesmode != null) {
            return _Imagesmode!!
        }
        _Imagesmode = ImageVector.Builder(
            name = "Imagesmode",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236f, 683f)
                lineTo(725f, 683f)
                lineTo(578f, 487f)
                lineTo(446f, 658f)
                lineTo(353f, 531f)
                lineTo(236f, 683f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(375.5f, 375.38f)
                quadTo(390f, 360.76f, 390f, 339.88f)
                quadTo(390f, 319f, 375.38f, 304.5f)
                quadTo(360.76f, 290f, 339.88f, 290f)
                quadTo(319f, 290f, 304.5f, 304.62f)
                quadTo(290f, 319.24f, 290f, 340.12f)
                quadTo(290f, 361f, 304.62f, 375.5f)
                quadTo(319.24f, 390f, 340.12f, 390f)
                quadTo(361f, 390f, 375.5f, 375.38f)
                close()
            }
        }.build()
        return _Imagesmode!!
    }

@Suppress("ObjectPropertyName")
private var _Imagesmode: ImageVector? = null
