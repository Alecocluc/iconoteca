package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.WidgetSmall: ImageVector
    get() {
        if (_WidgetSmall != null) {
            return _WidgetSmall!!
        }
        _WidgetSmall = ImageVector.Builder(
            name = "WidgetSmall",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(80f, 656f)
                lineTo(304f, 656f)
                lineTo(304f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(368f, 880f)
                lineTo(368f, 656f)
                lineTo(592f, 656f)
                lineTo(592f, 880f)
                lineTo(368f, 880f)
                close()
                moveTo(656f, 880f)
                lineTo(656f, 656f)
                lineTo(880f, 656f)
                lineTo(880f, 880f)
                lineTo(656f, 880f)
                close()
                moveTo(80f, 592f)
                lineTo(80f, 368f)
                lineTo(304f, 368f)
                lineTo(304f, 592f)
                lineTo(80f, 592f)
                close()
                moveTo(368f, 592f)
                lineTo(368f, 368f)
                lineTo(592f, 368f)
                lineTo(592f, 592f)
                lineTo(368f, 592f)
                close()
                moveTo(656f, 592f)
                lineTo(656f, 368f)
                lineTo(880f, 368f)
                lineTo(880f, 592f)
                lineTo(656f, 592f)
                close()
                moveTo(80f, 304f)
                lineTo(80f, 80f)
                lineTo(304f, 80f)
                lineTo(304f, 304f)
                lineTo(80f, 304f)
                close()
                moveTo(368f, 304f)
                lineTo(368f, 80f)
                lineTo(592f, 80f)
                lineTo(592f, 304f)
                lineTo(368f, 304f)
                close()
                moveTo(656f, 304f)
                lineTo(656f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 304f)
                lineTo(656f, 304f)
                close()
            }
        }.build()
        return _WidgetSmall!!
    }

@Suppress("ObjectPropertyName")
private var _WidgetSmall: ImageVector? = null
