package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Bookmarks: ImageVector
    get() {
        if (_Bookmarks != null) {
            return _Bookmarks!!
        }
        _Bookmarks = ImageVector.Builder(
            name = "Bookmarks",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 880f)
                lineTo(160f, 299f)
                quadTo(160f, 274.25f, 177.63f, 256.62f)
                quadTo(195.25f, 239f, 220f, 239f)
                lineTo(580f, 239f)
                quadTo(604.75f, 239f, 622.38f, 256.62f)
                quadTo(640f, 274.25f, 640f, 299f)
                lineTo(640f, 880f)
                lineTo(400f, 761f)
                lineTo(160f, 880f)
                close()
                moveTo(220f, 783f)
                lineTo(400f, 694f)
                lineTo(580f, 783f)
                lineTo(580f, 299f)
                lineTo(220f, 299f)
                lineTo(220f, 783f)
                close()
                moveTo(740f, 721f)
                lineTo(740f, 139f)
                lineTo(284f, 139f)
                lineTo(284f, 79f)
                lineTo(740f, 79f)
                quadTo(764.75f, 79f, 782.38f, 96.62f)
                quadTo(800f, 114.25f, 800f, 139f)
                lineTo(800f, 721f)
                lineTo(740f, 721f)
                close()
                moveTo(220f, 299f)
                lineTo(580f, 299f)
                lineTo(220f, 299f)
                close()
            }
        }.build()
        return _Bookmarks!!
    }

@Suppress("ObjectPropertyName")
private var _Bookmarks: ImageVector? = null
