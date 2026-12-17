package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Siren: ImageVector
    get() {
        if (_Siren != null) {
            return _Siren!!
        }
        _Siren = ImageVector.Builder(
            name = "Siren",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(327f, 521f)
                lineTo(387f, 521f)
                lineTo(387f, 398f)
                quadTo(387f, 359f, 414f, 331.5f)
                quadTo(441f, 304f, 480f, 304f)
                lineTo(480f, 244f)
                quadTo(416f, 244f, 371.5f, 289f)
                quadTo(327f, 334f, 327f, 398f)
                lineTo(327f, 521f)
                close()
                moveTo(80f, 840f)
                lineTo(80f, 615f)
                lineTo(203f, 615f)
                lineTo(203f, 398f)
                quadTo(203f, 283f, 284f, 201.5f)
                quadTo(365f, 120f, 480f, 120f)
                quadTo(595f, 120f, 676f, 201.5f)
                quadTo(757f, 283f, 757f, 398f)
                lineTo(757f, 615f)
                lineTo(880f, 615f)
                lineTo(880f, 840f)
                lineTo(80f, 840f)
                close()
            }
        }.build()
        return _Siren!!
    }

@Suppress("ObjectPropertyName")
private var _Siren: ImageVector? = null
