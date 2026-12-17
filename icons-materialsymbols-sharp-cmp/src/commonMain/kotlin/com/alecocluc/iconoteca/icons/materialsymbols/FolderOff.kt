package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.FolderOff: ImageVector
    get() {
        if (_FolderOff != null) {
            return _FolderOff!!
        }
        _FolderOff = ImageVector.Builder(
            name = "FolderOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(880f, 781f)
                lineTo(820f, 721f)
                lineTo(820f, 280f)
                lineTo(456f, 280f)
                lineTo(396f, 220f)
                lineTo(319f, 220f)
                lineTo(259f, 160f)
                lineTo(421f, 160f)
                lineTo(481f, 220f)
                lineTo(880f, 220f)
                lineTo(880f, 781f)
                close()
                moveTo(862f, 932f)
                lineTo(730f, 800f)
                lineTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(174f, 160f)
                lineTo(234f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(670f, 740f)
                lineTo(56f, 126f)
                lineTo(98f, 84f)
                lineTo(904f, 890f)
                lineTo(862f, 932f)
                close()
                moveTo(410f, 480f)
                close()
                moveTo(570f, 470f)
                close()
            }
        }.build()
        return _FolderOff!!
    }

@Suppress("ObjectPropertyName")
private var _FolderOff: ImageVector? = null
