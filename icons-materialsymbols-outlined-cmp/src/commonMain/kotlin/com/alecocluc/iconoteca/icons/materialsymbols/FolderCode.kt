package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FolderCode: ImageVector
    get() {
        if (_FolderCode != null) {
            return _FolderCode!!
        }
        _FolderCode = ImageVector.Builder(
            name = "FolderCode",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 770f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 781.5f)
                quadTo(80f, 763f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 197f, 98f, 178.5f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(421f, 160f)
                lineTo(481f, 220f)
                lineTo(820f, 220f)
                quadTo(843f, 220f, 861.5f, 238.5f)
                quadTo(880f, 257f, 880f, 280f)
                lineTo(880f, 581f)
                lineTo(820f, 581f)
                lineTo(820f, 280f)
                lineTo(456f, 280f)
                lineTo(396f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(435f, 740f)
                lineTo(435f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(625f, 899f)
                lineTo(495f, 770f)
                lineTo(625f, 641f)
                lineTo(667f, 683f)
                lineTo(580f, 770f)
                lineTo(667f, 857f)
                lineTo(625f, 899f)
                close()
                moveTo(789f, 899f)
                lineTo(747f, 857f)
                lineTo(834f, 770f)
                lineTo(747f, 683f)
                lineTo(789f, 641f)
                lineTo(919f, 770f)
                lineTo(789f, 899f)
                close()
            }
        }.build()
        return _FolderCode!!
    }

@Suppress("ObjectPropertyName")
private var _FolderCode: ImageVector? = null
