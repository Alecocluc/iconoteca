package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ViewList: ImageVector
    get() {
        if (_ViewList != null) {
            return _ViewList!!
        }
        _ViewList = ImageVector.Builder(
            name = "ViewList",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(350f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 603f)
                lineTo(350f, 603f)
                lineTo(350f, 740f)
                close()
                moveTo(140f, 357f)
                lineTo(290f, 357f)
                lineTo(290f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 357f)
                close()
                moveTo(140f, 544f)
                lineTo(290f, 544f)
                lineTo(290f, 417f)
                lineTo(140f, 417f)
                lineTo(140f, 544f)
                close()
                moveTo(140f, 740f)
                lineTo(290f, 740f)
                lineTo(290f, 603f)
                lineTo(140f, 603f)
                lineTo(140f, 740f)
                close()
                moveTo(350f, 544f)
                lineTo(820f, 544f)
                lineTo(820f, 417f)
                lineTo(350f, 417f)
                lineTo(350f, 544f)
                close()
                moveTo(350f, 357f)
                lineTo(820f, 357f)
                lineTo(820f, 220f)
                lineTo(350f, 220f)
                lineTo(350f, 357f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
            }
        }.build()
        return _ViewList!!
    }

@Suppress("ObjectPropertyName")
private var _ViewList: ImageVector? = null
