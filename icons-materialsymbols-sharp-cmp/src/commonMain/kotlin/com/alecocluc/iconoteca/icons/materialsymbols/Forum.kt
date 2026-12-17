package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Forum: ImageVector
    get() {
        if (_Forum != null) {
            return _Forum!!
        }
        _Forum = ImageVector.Builder(
            name = "Forum",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 720f)
                lineTo(240f, 580f)
                lineTo(740f, 580f)
                lineTo(740f, 240f)
                lineTo(880f, 240f)
                lineTo(880f, 879f)
                lineTo(721f, 720f)
                lineTo(240f, 720f)
                close()
                moveTo(80f, 680f)
                lineTo(80f, 80f)
                lineTo(680f, 80f)
                lineTo(680f, 520f)
                lineTo(240f, 520f)
                lineTo(80f, 680f)
                close()
                moveTo(140f, 535f)
                lineTo(215f, 460f)
                lineTo(620f, 460f)
                lineTo(620f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 535f)
                close()
                moveTo(140f, 460f)
                lineTo(140f, 140f)
                lineTo(140f, 460f)
                close()
            }
        }.build()
        return _Forum!!
    }

@Suppress("ObjectPropertyName")
private var _Forum: ImageVector? = null
