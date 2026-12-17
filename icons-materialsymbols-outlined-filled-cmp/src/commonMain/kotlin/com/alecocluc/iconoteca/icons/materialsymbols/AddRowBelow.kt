package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AddRowBelow: ImageVector
    get() {
        if (_AddRowBelow != null) {
            return _AddRowBelow!!
        }
        _AddRowBelow = ImageVector.Builder(
            name = "AddRowBelow",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 409f)
                lineTo(120f, 80f)
                lineTo(840f, 80f)
                lineTo(840f, 409f)
                lineTo(120f, 409f)
                close()
                moveTo(120f, 800f)
                lineTo(120f, 469f)
                lineTo(840f, 469f)
                lineTo(840f, 800f)
                lineTo(688f, 800f)
                quadTo(689f, 792.5f, 689.5f, 785.37f)
                quadTo(690f, 778.25f, 690f, 770f)
                quadTo(690f, 682f, 629.1f, 621f)
                quadTo(568.2f, 560f, 480f, 560f)
                quadTo(391.8f, 560f, 330.9f, 621.5f)
                quadTo(270f, 683f, 270f, 770f)
                quadTo(270f, 778.25f, 270.5f, 785.37f)
                quadTo(271f, 792.5f, 272f, 800f)
                lineTo(120f, 800f)
                close()
                moveTo(450f, 880f)
                lineTo(450f, 800f)
                lineTo(370f, 800f)
                lineTo(370f, 740f)
                lineTo(450f, 740f)
                lineTo(450f, 660f)
                lineTo(510f, 660f)
                lineTo(510f, 740f)
                lineTo(590f, 740f)
                lineTo(590f, 800f)
                lineTo(510f, 800f)
                lineTo(510f, 880f)
                lineTo(450f, 880f)
                close()
            }
        }.build()
        return _AddRowBelow!!
    }

@Suppress("ObjectPropertyName")
private var _AddRowBelow: ImageVector? = null
