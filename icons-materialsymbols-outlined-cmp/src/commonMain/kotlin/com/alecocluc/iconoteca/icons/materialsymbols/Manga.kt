package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Manga: ImageVector
    get() {
        if (_Manga != null) {
            return _Manga!!
        }
        _Manga = ImageVector.Builder(
            name = "Manga",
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
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(425f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 381f)
                lineTo(793f, 358f)
                lineTo(680f, 393f)
                lineTo(584f, 362f)
                lineTo(523.7f, 444.62f)
                lineTo(427f, 476f)
                lineTo(427f, 577.88f)
                lineTo(367f, 660f)
                lineTo(425f, 740f)
                close()
                moveTo(351f, 740f)
                lineTo(293f, 660f)
                lineTo(367f, 558.13f)
                lineTo(367f, 432f)
                lineTo(487f, 394f)
                lineTo(561f, 292f)
                lineTo(680f, 331f)
                lineTo(820f, 284f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(351f, 740f)
                close()
                moveTo(427f, 476f)
                close()
            }
        }.build()
        return _Manga!!
    }

@Suppress("ObjectPropertyName")
private var _Manga: ImageVector? = null
