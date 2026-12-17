package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.AddRowBelow: ImageVector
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
                moveTo(180f, 409f)
                lineTo(780f, 409f)
                lineTo(780f, 140f)
                lineTo(180f, 140f)
                lineTo(180f, 409f)
                close()
                moveTo(120f, 800f)
                lineTo(120f, 80f)
                lineTo(840f, 80f)
                lineTo(840f, 800f)
                lineTo(690f, 800f)
                lineTo(690f, 740f)
                lineTo(780f, 740f)
                lineTo(780f, 469f)
                lineTo(180f, 469f)
                lineTo(180f, 740f)
                lineTo(270f, 740f)
                lineTo(270f, 800f)
                lineTo(120f, 800f)
                close()
                moveTo(480f, 469f)
                close()
                moveTo(480f, 409f)
                lineTo(480f, 469f)
                lineTo(480f, 409f)
                close()
                moveTo(480f, 409f)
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
