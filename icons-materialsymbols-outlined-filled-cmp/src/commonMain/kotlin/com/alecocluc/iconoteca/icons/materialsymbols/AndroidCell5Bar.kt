package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AndroidCell5Bar: ImageVector
    get() {
        if (_AndroidCell5Bar != null) {
            return _AndroidCell5Bar!!
        }
        _AndroidCell5Bar = ImageVector.Builder(
            name = "AndroidCell5Bar",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 800f)
                lineTo(40f, 575f)
                lineTo(140f, 575f)
                lineTo(140f, 800f)
                lineTo(40f, 800f)
                close()
                moveTo(235f, 800f)
                lineTo(235f, 492f)
                lineTo(335f, 492f)
                lineTo(335f, 800f)
                lineTo(235f, 800f)
                close()
                moveTo(430f, 800f)
                lineTo(430f, 367f)
                lineTo(530f, 367f)
                lineTo(530f, 800f)
                lineTo(430f, 800f)
                close()
                moveTo(625f, 800f)
                lineTo(625f, 285f)
                lineTo(725f, 285f)
                lineTo(725f, 800f)
                lineTo(625f, 800f)
                close()
                moveTo(820f, 800f)
                lineTo(820f, 160f)
                lineTo(920f, 160f)
                lineTo(920f, 800f)
                lineTo(820f, 800f)
                close()
            }
        }.build()
        return _AndroidCell5Bar!!
    }

@Suppress("ObjectPropertyName")
private var _AndroidCell5Bar: ImageVector? = null
