package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SignalCellularAdd: ImageVector
    get() {
        if (_SignalCellularAdd != null) {
            return _SignalCellularAdd!!
        }
        _SignalCellularAdd = ImageVector.Builder(
            name = "SignalCellularAdd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(880f, 80f)
                lineTo(880f, 548f)
                quadTo(866f, 540f, 851.16f, 533.5f)
                quadTo(836.32f, 527f, 820f, 523f)
                lineTo(820f, 224f)
                lineTo(224f, 820f)
                lineTo(577f, 820f)
                quadTo(585f, 837f, 595.46f, 852.09f)
                quadTo(605.92f, 867.18f, 619f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(740f, 880f)
                lineTo(740f, 760f)
                lineTo(620f, 760f)
                lineTo(620f, 700f)
                lineTo(740f, 700f)
                lineTo(740f, 580f)
                lineTo(800f, 580f)
                lineTo(800f, 700f)
                lineTo(920f, 700f)
                lineTo(920f, 760f)
                lineTo(800f, 760f)
                lineTo(800f, 880f)
                lineTo(740f, 880f)
                close()
                moveTo(224f, 820f)
                lineTo(820f, 224f)
                lineTo(632.5f, 411.5f)
                lineTo(490f, 554f)
                lineTo(363.45f, 680.55f)
                lineTo(224f, 820f)
                close()
            }
        }.build()
        return _SignalCellularAdd!!
    }

@Suppress("ObjectPropertyName")
private var _SignalCellularAdd: ImageVector? = null
