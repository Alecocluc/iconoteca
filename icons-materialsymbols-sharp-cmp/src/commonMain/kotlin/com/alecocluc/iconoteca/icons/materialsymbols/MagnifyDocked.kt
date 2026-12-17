package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MagnifyDocked: ImageVector
    get() {
        if (_MagnifyDocked != null) {
            return _MagnifyDocked!!
        }
        _MagnifyDocked = ImageVector.Builder(
            name = "MagnifyDocked",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(140f, 700f)
                lineTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 700f)
                lineTo(140f, 700f)
                close()
                moveTo(140f, 640f)
                lineTo(820f, 640f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 640f)
                close()
                moveTo(570f, 550f)
                lineTo(630f, 550f)
                lineTo(630f, 460f)
                lineTo(720f, 460f)
                lineTo(720f, 400f)
                lineTo(630f, 400f)
                lineTo(630f, 310f)
                lineTo(570f, 310f)
                lineTo(570f, 400f)
                lineTo(480f, 400f)
                lineTo(480f, 460f)
                lineTo(570f, 460f)
                lineTo(570f, 550f)
                close()
                moveTo(140f, 700f)
                lineTo(140f, 740f)
                lineTo(140f, 700f)
                close()
            }
        }.build()
        return _MagnifyDocked!!
    }

@Suppress("ObjectPropertyName")
private var _MagnifyDocked: ImageVector? = null
