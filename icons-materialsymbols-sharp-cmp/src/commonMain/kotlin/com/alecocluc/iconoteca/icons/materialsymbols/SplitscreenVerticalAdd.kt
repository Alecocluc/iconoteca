package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.SplitscreenVerticalAdd: ImageVector
    get() {
        if (_SplitscreenVerticalAdd != null) {
            return _SplitscreenVerticalAdd!!
        }
        _SplitscreenVerticalAdd = ImageVector.Builder(
            name = "SplitscreenVerticalAdd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(780f, 180f)
                lineTo(620f, 180f)
                lineTo(624f, 180f)
                lineTo(592f, 180f)
                lineTo(780f, 180f)
                close()
                moveTo(532f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 620f)
                lineTo(780f, 620f)
                lineTo(780f, 180f)
                lineTo(592f, 180f)
                lineTo(592f, 840f)
                lineTo(532f, 840f)
                lineTo(532f, 120f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(427f, 120f)
                lineTo(427f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(367f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(367f, 780f)
                lineTo(367f, 180f)
                close()
                moveTo(367f, 180f)
                lineTo(180f, 180f)
                lineTo(367f, 180f)
                close()
                moveTo(780f, 920f)
                lineTo(780f, 840f)
                lineTo(700f, 840f)
                lineTo(700f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 700f)
                lineTo(840f, 700f)
                lineTo(840f, 780f)
                lineTo(920f, 780f)
                lineTo(920f, 840f)
                lineTo(840f, 840f)
                lineTo(840f, 920f)
                lineTo(780f, 920f)
                close()
            }
        }.build()
        return _SplitscreenVerticalAdd!!
    }

@Suppress("ObjectPropertyName")
private var _SplitscreenVerticalAdd: ImageVector? = null
