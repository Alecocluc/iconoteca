package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.LogoDev: ImageVector
    get() {
        if (_LogoDev != null) {
            return _LogoDev!!
        }
        _LogoDev = ImageVector.Builder(
            name = "LogoDev",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 603f)
                lineTo(344f, 603f)
                lineTo(366f, 580f)
                lineTo(366f, 379f)
                lineTo(344f, 357f)
                lineTo(216f, 357f)
                lineTo(216f, 603f)
                close()
                moveTo(266f, 553f)
                lineTo(266f, 407f)
                lineTo(316f, 407f)
                lineTo(316f, 553f)
                lineTo(266f, 553f)
                close()
                moveTo(452f, 553f)
                lineTo(452f, 501f)
                lineTo(504f, 501f)
                lineTo(504f, 458f)
                lineTo(452f, 458f)
                lineTo(452f, 407f)
                lineTo(534f, 407f)
                lineTo(534f, 357f)
                lineTo(402f, 357f)
                lineTo(402f, 603f)
                lineTo(534f, 603f)
                lineTo(534f, 553f)
                lineTo(452f, 553f)
                close()
                moveTo(663f, 527f)
                lineTo(610f, 357f)
                lineTo(558f, 357f)
                lineTo(633f, 602f)
                lineTo(693f, 602f)
                lineTo(768f, 357f)
                lineTo(716f, 357f)
                lineTo(663f, 527f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _LogoDev!!
    }

@Suppress("ObjectPropertyName")
private var _LogoDev: ImageVector? = null
