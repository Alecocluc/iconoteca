package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.CurtainsClosed: ImageVector
    get() {
        if (_CurtainsClosed != null) {
            return _CurtainsClosed!!
        }
        _CurtainsClosed = ImageVector.Builder(
            name = "CurtainsClosed",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 840f)
                lineTo(80f, 780f)
                lineTo(160f, 780f)
                lineTo(160f, 120f)
                lineTo(800f, 120f)
                lineTo(800f, 780f)
                lineTo(880f, 780f)
                lineTo(880f, 840f)
                lineTo(80f, 840f)
                close()
                moveTo(220f, 780f)
                lineTo(365f, 780f)
                lineTo(365f, 180f)
                lineTo(220f, 180f)
                lineTo(220f, 780f)
                close()
                moveTo(425f, 780f)
                lineTo(535f, 780f)
                lineTo(535f, 180f)
                lineTo(425f, 180f)
                lineTo(425f, 780f)
                close()
                moveTo(595f, 780f)
                lineTo(740f, 780f)
                lineTo(740f, 180f)
                lineTo(595f, 180f)
                lineTo(595f, 780f)
                close()
                moveTo(220f, 780f)
                lineTo(220f, 180f)
                lineTo(220f, 780f)
                close()
                moveTo(740f, 780f)
                lineTo(740f, 180f)
                lineTo(740f, 780f)
                close()
            }
        }.build()
        return _CurtainsClosed!!
    }

@Suppress("ObjectPropertyName")
private var _CurtainsClosed: ImageVector? = null
