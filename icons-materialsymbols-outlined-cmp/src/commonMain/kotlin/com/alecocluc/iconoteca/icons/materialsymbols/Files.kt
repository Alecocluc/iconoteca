package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Files: ImageVector
    get() {
        if (_Files != null) {
            return _Files!!
        }
        _Files = ImageVector.Builder(
            name = "Files",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(115.25f, 800f, 97.63f, 782.37f)
                quadTo(80f, 764.75f, 80f, 740f)
                lineTo(80f, 300f)
                quadTo(80f, 275.25f, 97.63f, 257.62f)
                quadTo(115.25f, 240f, 140f, 240f)
                lineTo(394f, 240f)
                lineTo(474f, 160f)
                lineTo(820f, 160f)
                quadTo(844.75f, 160f, 862.38f, 177.62f)
                quadTo(880f, 195.25f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764.75f, 862.38f, 782.37f)
                quadTo(844.75f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(199f, 520f)
                lineTo(440f, 520f)
                lineTo(440f, 279f)
                lineTo(199f, 520f)
                close()
                moveTo(140f, 494f)
                lineTo(334f, 300f)
                lineTo(140f, 300f)
                lineTo(140f, 494f)
                close()
                moveTo(140f, 580f)
                lineTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(500f, 220f)
                lineTo(500f, 520f)
                quadTo(500f, 544.75f, 482.38f, 562.37f)
                quadTo(464.75f, 580f, 440f, 580f)
                lineTo(140f, 580f)
                close()
                moveTo(450f, 450f)
                close()
            }
        }.build()
        return _Files!!
    }

@Suppress("ObjectPropertyName")
private var _Files: ImageVector? = null
