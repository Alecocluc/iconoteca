package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Exposure: ImageVector
    get() {
        if (_Exposure != null) {
            return _Exposure!!
        }
        _Exposure = ImageVector.Builder(
            name = "Exposure",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(594f, 732f)
                lineTo(594f, 644f)
                lineTo(506f, 644f)
                lineTo(506f, 594f)
                lineTo(594f, 594f)
                lineTo(594f, 506f)
                lineTo(644f, 506f)
                lineTo(644f, 594f)
                lineTo(732f, 594f)
                lineTo(732f, 644f)
                lineTo(644f, 644f)
                lineTo(644f, 732f)
                lineTo(594f, 732f)
                close()
                moveTo(228f, 322f)
                lineTo(430f, 322f)
                lineTo(430f, 272f)
                lineTo(228f, 272f)
                lineTo(228f, 322f)
                close()
            }
        }.build()
        return _Exposure!!
    }

@Suppress("ObjectPropertyName")
private var _Exposure: ImageVector? = null
