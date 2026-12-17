package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SignalCellularPause: ImageVector
    get() {
        if (_SignalCellularPause != null) {
            return _SignalCellularPause!!
        }
        _SignalCellularPause = ImageVector.Builder(
            name = "SignalCellularPause",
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
                lineTo(880f, 570f)
                lineTo(820f, 570f)
                lineTo(820f, 225f)
                lineTo(224f, 820f)
                lineTo(570f, 820f)
                lineTo(570f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(650f, 880f)
                lineTo(650f, 650f)
                lineTo(710f, 650f)
                lineTo(710f, 880f)
                lineTo(650f, 880f)
                close()
                moveTo(790f, 880f)
                lineTo(790f, 650f)
                lineTo(850f, 650f)
                lineTo(850f, 880f)
                lineTo(790f, 880f)
                close()
                moveTo(522f, 522f)
                close()
            }
        }.build()
        return _SignalCellularPause!!
    }

@Suppress("ObjectPropertyName")
private var _SignalCellularPause: ImageVector? = null
