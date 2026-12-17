package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.WidthNormal: ImageVector
    get() {
        if (_WidthNormal != null) {
            return _WidthNormal!!
        }
        _WidthNormal = ImageVector.Builder(
            name = "WidthNormal",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(327f, 740f)
                lineTo(327f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(387f, 740f)
                lineTo(573f, 740f)
                lineTo(573f, 220f)
                lineTo(387f, 220f)
                lineTo(387f, 740f)
                close()
                moveTo(633f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(633f, 220f)
                lineTo(633f, 740f)
                close()
                moveTo(387f, 220f)
                lineTo(387f, 740f)
                lineTo(387f, 220f)
                close()
            }
        }.build()
        return _WidthNormal!!
    }

@Suppress("ObjectPropertyName")
private var _WidthNormal: ImageVector? = null
