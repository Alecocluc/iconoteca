package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TabUnselected: ImageVector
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
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(140f, 740f)
                lineTo(140f, 800f)
                close()
                moveTo(80f, 640f)
                lineTo(80f, 580f)
                lineTo(140f, 580f)
                lineTo(140f, 640f)
                lineTo(80f, 640f)
                close()
                moveTo(80f, 480f)
                lineTo(80f, 420f)
                lineTo(140f, 420f)
                lineTo(140f, 480f)
                lineTo(80f, 480f)
                close()
                moveTo(80f, 320f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(240f, 160f)
                lineTo(240f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 320f)
                lineTo(80f, 320f)
                close()
                moveTo(240f, 800f)
                lineTo(240f, 740f)
                lineTo(300f, 740f)
                lineTo(300f, 800f)
                lineTo(240f, 800f)
                close()
                moveTo(340f, 220f)
                lineTo(340f, 160f)
                lineTo(400f, 160f)
                lineTo(400f, 220f)
                lineTo(340f, 220f)
                close()
                moveTo(400f, 800f)
                lineTo(400f, 740f)
                lineTo(460f, 740f)
                lineTo(460f, 800f)
                lineTo(400f, 800f)
                close()
                moveTo(500f, 380f)
                lineTo(500f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 380f)
                lineTo(500f, 380f)
                close()
                moveTo(560f, 800f)
                lineTo(560f, 740f)
                lineTo(620f, 740f)
                lineTo(620f, 800f)
                lineTo(560f, 800f)
                close()
                moveTo(720f, 800f)
                lineTo(720f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 640f)
                lineTo(880f, 640f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(720f, 800f)
                close()
                moveTo(820f, 540f)
                lineTo(820f, 480f)
                lineTo(880f, 480f)
                lineTo(880f, 540f)
                lineTo(820f, 540f)
                close()
            }
        }.build()
        return _TabUnselected!!
    }

@Suppress("ObjectPropertyName")
private var _TabUnselected: ImageVector? = null
