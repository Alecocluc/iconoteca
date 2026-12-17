package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ViewWeek: ImageVector
    get() {
        if (_ViewWeek != null) {
            return _ViewWeek!!
        }
        _ViewWeek = ImageVector.Builder(
            name = "ViewWeek",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(81f, 800f)
                lineTo(81f, 160f)
                lineTo(311f, 160f)
                lineTo(311f, 800f)
                lineTo(81f, 800f)
                close()
                moveTo(371f, 800f)
                lineTo(371f, 160f)
                lineTo(590f, 160f)
                lineTo(590f, 800f)
                lineTo(371f, 800f)
                close()
                moveTo(650f, 800f)
                lineTo(650f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(650f, 800f)
                close()
            }
        }.build()
        return _ViewWeek!!
    }

@Suppress("ObjectPropertyName")
private var _ViewWeek: ImageVector? = null
