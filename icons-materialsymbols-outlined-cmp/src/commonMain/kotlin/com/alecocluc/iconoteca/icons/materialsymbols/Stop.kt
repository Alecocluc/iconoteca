package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Stop: ImageVector
    get() {
        if (_Stop != null) {
            return _Stop!!
        }
        _Stop = ImageVector.Builder(
            name = "Stop",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(300f, 300f)
                lineTo(300f, 660f)
                lineTo(300f, 300f)
                close()
                moveTo(240f, 720f)
                lineTo(240f, 240f)
                lineTo(720f, 240f)
                lineTo(720f, 720f)
                lineTo(240f, 720f)
                close()
                moveTo(300f, 660f)
                lineTo(660f, 660f)
                lineTo(660f, 300f)
                lineTo(300f, 300f)
                lineTo(300f, 660f)
                close()
            }
        }.build()
        return _Stop!!
    }

@Suppress("ObjectPropertyName")
private var _Stop: ImageVector? = null
