package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Warehouse: ImageVector
    get() {
        if (_Warehouse != null) {
            return _Warehouse!!
        }
        _Warehouse = ImageVector.Builder(
            name = "Warehouse",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 840f)
                lineTo(80f, 280f)
                lineTo(480f, 120f)
                lineTo(880f, 280f)
                lineTo(880f, 840f)
                lineTo(640f, 840f)
                lineTo(640f, 520f)
                lineTo(320f, 520f)
                lineTo(320f, 840f)
                lineTo(80f, 840f)
                close()
                moveTo(370f, 840f)
                lineTo(370f, 780f)
                lineTo(430f, 780f)
                lineTo(430f, 840f)
                lineTo(370f, 840f)
                close()
                moveTo(450f, 720f)
                lineTo(450f, 660f)
                lineTo(510f, 660f)
                lineTo(510f, 720f)
                lineTo(450f, 720f)
                close()
                moveTo(530f, 840f)
                lineTo(530f, 780f)
                lineTo(590f, 780f)
                lineTo(590f, 840f)
                lineTo(530f, 840f)
                close()
            }
        }.build()
        return _Warehouse!!
    }

@Suppress("ObjectPropertyName")
private var _Warehouse: ImageVector? = null
