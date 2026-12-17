package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FirstPage: ImageVector
    get() {
        if (_FirstPage != null) {
            return _FirstPage!!
        }
        _FirstPage = ImageVector.Builder(
            name = "FirstPage",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 720f)
                lineTo(240f, 240f)
                lineTo(300f, 240f)
                lineTo(300f, 720f)
                lineTo(240f, 720f)
                close()
                moveTo(687f, 717f)
                lineTo(453f, 483f)
                lineTo(687f, 249f)
                lineTo(730f, 292f)
                lineTo(539f, 483f)
                lineTo(730f, 674f)
                lineTo(687f, 717f)
                close()
            }
        }.build()
        return _FirstPage!!
    }

@Suppress("ObjectPropertyName")
private var _FirstPage: ImageVector? = null
