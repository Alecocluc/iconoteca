package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LastPage: ImageVector
    get() {
        if (_LastPage != null) {
            return _LastPage!!
        }
        _LastPage = ImageVector.Builder(
            name = "LastPage",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(272f, 715f)
                lineTo(229f, 672f)
                lineTo(421f, 480f)
                lineTo(229f, 288f)
                lineTo(272f, 245f)
                lineTo(507f, 480f)
                lineTo(272f, 715f)
                close()
                moveTo(660f, 720f)
                lineTo(660f, 240f)
                lineTo(720f, 240f)
                lineTo(720f, 720f)
                lineTo(660f, 720f)
                close()
            }
        }.build()
        return _LastPage!!
    }

@Suppress("ObjectPropertyName")
private var _LastPage: ImageVector? = null
