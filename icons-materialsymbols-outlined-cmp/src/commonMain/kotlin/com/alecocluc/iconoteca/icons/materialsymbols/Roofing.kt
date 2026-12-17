package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Roofing: ImageVector
    get() {
        if (_Roofing != null) {
            return _Roofing!!
        }
        _Roofing = ImageVector.Builder(
            name = "Roofing",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(367f, 800f)
                lineTo(367f, 574f)
                lineTo(593f, 574f)
                lineTo(593f, 800f)
                lineTo(367f, 800f)
                close()
                moveTo(427f, 740f)
                lineTo(533f, 740f)
                lineTo(533f, 634f)
                lineTo(427f, 634f)
                lineTo(427f, 740f)
                close()
                moveTo(76f, 504f)
                lineTo(40f, 456f)
                lineTo(480f, 119f)
                lineTo(658f, 255f)
                lineTo(658f, 160f)
                lineTo(758f, 160f)
                lineTo(758f, 332f)
                lineTo(920f, 456f)
                lineTo(884f, 504f)
                lineTo(480f, 195f)
                lineTo(76f, 504f)
                close()
                moveTo(480f, 687f)
                close()
            }
        }.build()
        return _Roofing!!
    }

@Suppress("ObjectPropertyName")
private var _Roofing: ImageVector? = null
