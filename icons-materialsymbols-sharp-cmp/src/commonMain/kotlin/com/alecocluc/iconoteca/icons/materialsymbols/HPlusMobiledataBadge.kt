package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.HPlusMobiledataBadge: ImageVector
    get() {
        if (_HPlusMobiledataBadge != null) {
            return _HPlusMobiledataBadge!!
        }
        _HPlusMobiledataBadge = ImageVector.Builder(
            name = "HPlusMobiledataBadge",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 680f)
                lineTo(240f, 680f)
                lineTo(240f, 510f)
                lineTo(440f, 510f)
                lineTo(440f, 680f)
                lineTo(500f, 680f)
                lineTo(500f, 280f)
                lineTo(440f, 280f)
                lineTo(440f, 450f)
                lineTo(240f, 450f)
                lineTo(240f, 280f)
                lineTo(180f, 280f)
                lineTo(180f, 680f)
                close()
                moveTo(635f, 595f)
                lineTo(695f, 595f)
                lineTo(695f, 510f)
                lineTo(780f, 510f)
                lineTo(780f, 450f)
                lineTo(695f, 450f)
                lineTo(695f, 365f)
                lineTo(635f, 365f)
                lineTo(635f, 450f)
                lineTo(550f, 450f)
                lineTo(550f, 510f)
                lineTo(635f, 510f)
                lineTo(635f, 595f)
                close()
                moveTo(40f, 840f)
                lineTo(40f, 120f)
                lineTo(920f, 120f)
                lineTo(920f, 840f)
                lineTo(40f, 840f)
                close()
                moveTo(100f, 780f)
                lineTo(860f, 780f)
                lineTo(860f, 180f)
                lineTo(100f, 180f)
                lineTo(100f, 780f)
                close()
                moveTo(100f, 780f)
                lineTo(100f, 180f)
                lineTo(100f, 780f)
                close()
            }
        }.build()
        return _HPlusMobiledataBadge!!
    }

@Suppress("ObjectPropertyName")
private var _HPlusMobiledataBadge: ImageVector? = null
