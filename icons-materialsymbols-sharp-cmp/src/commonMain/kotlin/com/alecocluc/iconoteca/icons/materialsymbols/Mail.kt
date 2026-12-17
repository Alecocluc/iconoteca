package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Mail: ImageVector
    get() {
        if (_Mail != null) {
            return _Mail!!
        }
        _Mail = ImageVector.Builder(
            name = "Mail",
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
                moveTo(480f, 498f)
                lineTo(140f, 275f)
                lineTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 275f)
                lineTo(480f, 498f)
                close()
                moveTo(480f, 438f)
                lineTo(816f, 220f)
                lineTo(145f, 220f)
                lineTo(480f, 438f)
                close()
                moveTo(140f, 275f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(140f, 275f)
                close()
            }
        }.build()
        return _Mail!!
    }

@Suppress("ObjectPropertyName")
private var _Mail: ImageVector? = null
