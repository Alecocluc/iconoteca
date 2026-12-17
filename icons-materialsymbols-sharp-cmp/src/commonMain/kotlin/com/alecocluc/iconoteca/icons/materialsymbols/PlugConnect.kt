package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.PlugConnect: ImageVector
    get() {
        if (_PlugConnect != null) {
            return _PlugConnect!!
        }
        _PlugConnect = ImageVector.Builder(
            name = "PlugConnect",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 800f)
                lineTo(280f, 758.57f)
                lineTo(120f, 758.57f)
                lineTo(120f, 510f)
                lineTo(40f, 510f)
                lineTo(40f, 450f)
                lineTo(120f, 450f)
                lineTo(120f, 202f)
                lineTo(280f, 202f)
                lineTo(280f, 160f)
                lineTo(340f, 160f)
                lineTo(340f, 800f)
                lineTo(280f, 800f)
                close()
                moveTo(180f, 699f)
                lineTo(280f, 699f)
                lineTo(280f, 262f)
                lineTo(180f, 262f)
                lineTo(180f, 699f)
                close()
                moveTo(620f, 800f)
                lineTo(620f, 635f)
                lineTo(440f, 635f)
                lineTo(440f, 575f)
                lineTo(620f, 575f)
                lineTo(620f, 386f)
                lineTo(440f, 386f)
                lineTo(440f, 326f)
                lineTo(620f, 326f)
                lineTo(620f, 160f)
                lineTo(680f, 160f)
                lineTo(680f, 202f)
                lineTo(840f, 202f)
                lineTo(840f, 450f)
                lineTo(920f, 450f)
                lineTo(920f, 510f)
                lineTo(840f, 510f)
                lineTo(840f, 758.57f)
                lineTo(680f, 758.57f)
                lineTo(680f, 800f)
                lineTo(620f, 800f)
                close()
                moveTo(680f, 699f)
                lineTo(780f, 699f)
                lineTo(780f, 262f)
                lineTo(680f, 262f)
                lineTo(680f, 699f)
                close()
                moveTo(280f, 480f)
                close()
                moveTo(680f, 480f)
                close()
            }
        }.build()
        return _PlugConnect!!
    }

@Suppress("ObjectPropertyName")
private var _PlugConnect: ImageVector? = null
