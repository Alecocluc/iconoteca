package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Scoreboard: ImageVector
    get() {
        if (_Scoreboard != null) {
            return _Scoreboard!!
        }
        _Scoreboard = ImageVector.Builder(
            name = "Scoreboard",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(573f, 595f)
                lineTo(573f, 365f)
                lineTo(742f, 365f)
                lineTo(742f, 595f)
                lineTo(573f, 595f)
                close()
                moveTo(623f, 545f)
                lineTo(692f, 545f)
                lineTo(692f, 415f)
                lineTo(623f, 415f)
                lineTo(623f, 545f)
                close()
                moveTo(218f, 595f)
                lineTo(218f, 456f)
                lineTo(337f, 456f)
                lineTo(337f, 415f)
                lineTo(218f, 415f)
                lineTo(218f, 365f)
                lineTo(387f, 365f)
                lineTo(387f, 504f)
                lineTo(268f, 504f)
                lineTo(268f, 545f)
                lineTo(387f, 545f)
                lineTo(387f, 595f)
                lineTo(218f, 595f)
                close()
                moveTo(455f, 437f)
                lineTo(455f, 377f)
                lineTo(505f, 377f)
                lineTo(505f, 437f)
                lineTo(455f, 437f)
                close()
                moveTo(455f, 583f)
                lineTo(455f, 523f)
                lineTo(505f, 523f)
                lineTo(505f, 583f)
                lineTo(455f, 583f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(290f, 160f)
                lineTo(290f, 80f)
                lineTo(350f, 80f)
                lineTo(350f, 160f)
                lineTo(610f, 160f)
                lineTo(610f, 80f)
                lineTo(670f, 80f)
                lineTo(670f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(150f, 730f)
                lineTo(455f, 730f)
                lineTo(455f, 670f)
                lineTo(505f, 670f)
                lineTo(505f, 730f)
                lineTo(810f, 730f)
                lineTo(810f, 230f)
                lineTo(505f, 230f)
                lineTo(505f, 290f)
                lineTo(455f, 290f)
                lineTo(455f, 230f)
                lineTo(150f, 230f)
                lineTo(150f, 730f)
                close()
                moveTo(150f, 730f)
                lineTo(150f, 230f)
                lineTo(150f, 730f)
                close()
            }
        }.build()
        return _Scoreboard!!
    }

@Suppress("ObjectPropertyName")
private var _Scoreboard: ImageVector? = null
