package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.TabUnselected: ImageVector
    get() {
        if (_TabUnselected != null) {
            return _TabUnselected!!
        }
        _TabUnselected = ImageVector.Builder(
            name = "TabUnselected",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 740f)
                lineTo(140f, 740f)
                lineTo(140f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(80f, 651f)
                lineTo(80f, 566f)
                lineTo(140f, 566f)
                lineTo(140f, 651f)
                lineTo(80f, 651f)
                close()
                moveTo(80f, 478f)
                lineTo(80f, 393f)
                lineTo(140f, 393f)
                lineTo(140f, 478f)
                lineTo(80f, 478f)
                close()
                moveTo(80f, 305f)
                lineTo(80f, 160f)
                lineTo(223f, 160f)
                lineTo(223f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 305f)
                lineTo(80f, 305f)
                close()
                moveTo(228f, 800f)
                lineTo(228f, 740f)
                lineTo(310f, 740f)
                lineTo(310f, 800f)
                lineTo(228f, 800f)
                close()
                moveTo(310f, 220f)
                lineTo(310f, 160f)
                lineTo(393f, 160f)
                lineTo(393f, 220f)
                lineTo(310f, 220f)
                close()
                moveTo(398f, 800f)
                lineTo(398f, 740f)
                lineTo(480f, 740f)
                lineTo(480f, 800f)
                lineTo(398f, 800f)
                close()
                moveTo(480f, 394f)
                lineTo(480f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 394f)
                lineTo(480f, 394f)
                close()
                moveTo(568f, 800f)
                lineTo(568f, 740f)
                lineTo(650f, 740f)
                lineTo(650f, 800f)
                lineTo(568f, 800f)
                close()
                moveTo(738f, 800f)
                lineTo(738f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 655f)
                lineTo(880f, 655f)
                lineTo(880f, 800f)
                lineTo(738f, 800f)
                close()
                moveTo(820f, 567f)
                lineTo(820f, 482f)
                lineTo(880f, 482f)
                lineTo(880f, 567f)
                lineTo(820f, 567f)
                close()
            }
        }.build()
        return _TabUnselected!!
    }

@Suppress("ObjectPropertyName")
private var _TabUnselected: ImageVector? = null
