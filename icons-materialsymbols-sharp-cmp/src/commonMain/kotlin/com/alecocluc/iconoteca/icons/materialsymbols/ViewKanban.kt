package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ViewKanban: ImageVector
    get() {
        if (_ViewKanban != null) {
            return _ViewKanban!!
        }
        _ViewKanban = ImageVector.Builder(
            name = "ViewKanban",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(279f, 683f)
                lineTo(339f, 683f)
                lineTo(339f, 277f)
                lineTo(279f, 277f)
                lineTo(279f, 683f)
                close()
                moveTo(450f, 483f)
                lineTo(510f, 483f)
                lineTo(510f, 277f)
                lineTo(450f, 277f)
                lineTo(450f, 483f)
                close()
                moveTo(621f, 603f)
                lineTo(681f, 603f)
                lineTo(681f, 277f)
                lineTo(621f, 277f)
                lineTo(621f, 603f)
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
            }
        }.build()
        return _ViewKanban!!
    }

@Suppress("ObjectPropertyName")
private var _ViewKanban: ImageVector? = null
