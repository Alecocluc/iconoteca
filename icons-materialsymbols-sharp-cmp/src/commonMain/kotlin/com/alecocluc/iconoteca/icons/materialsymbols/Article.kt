package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Article: ImageVector
    get() {
        if (_Article != null) {
            return _Article!!
        }
        _Article = ImageVector.Builder(
            name = "Article",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(277f, 681f)
                lineTo(552f, 681f)
                lineTo(552f, 621f)
                lineTo(277f, 621f)
                lineTo(277f, 681f)
                close()
                moveTo(277f, 510f)
                lineTo(683f, 510f)
                lineTo(683f, 450f)
                lineTo(277f, 450f)
                lineTo(277f, 510f)
                close()
                moveTo(277f, 339f)
                lineTo(683f, 339f)
                lineTo(683f, 279f)
                lineTo(277f, 279f)
                lineTo(277f, 339f)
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
        return _Article!!
    }

@Suppress("ObjectPropertyName")
private var _Article: ImageVector? = null
