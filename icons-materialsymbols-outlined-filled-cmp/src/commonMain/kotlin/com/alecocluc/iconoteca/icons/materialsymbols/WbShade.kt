package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.WbShade: ImageVector
    get() {
        if (_WbShade != null) {
            return _WbShade!!
        }
        _WbShade = ImageVector.Builder(
            name = "WbShade",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(792f, 800f)
                lineTo(540f, 548f)
                lineTo(540f, 461f)
                lineTo(879f, 800f)
                lineTo(792f, 800f)
                close()
                moveTo(540f, 800f)
                lineTo(540f, 623f)
                lineTo(717f, 800f)
                lineTo(540f, 800f)
                close()
                moveTo(140f, 800f)
                lineTo(140f, 390f)
                lineTo(80f, 390f)
                lineTo(310f, 160f)
                lineTo(540f, 390f)
                lineTo(480f, 390f)
                lineTo(480f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(270f, 545f)
                lineTo(350f, 545f)
                lineTo(350f, 390f)
                lineTo(270f, 390f)
                lineTo(270f, 545f)
                close()
            }
        }.build()
        return _WbShade!!
    }

@Suppress("ObjectPropertyName")
private var _WbShade: ImageVector? = null
