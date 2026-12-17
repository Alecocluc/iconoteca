package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.FolderDelete: ImageVector
    get() {
        if (_FolderDelete != null) {
            return _FolderDelete!!
        }
        _FolderDelete = ImageVector.Builder(
            name = "FolderDelete",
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
                lineTo(421f, 160f)
                lineTo(481f, 220f)
                lineTo(880f, 220f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 280f)
                lineTo(456f, 280f)
                lineTo(396f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(500f, 680f)
                lineTo(720f, 680f)
                lineTo(720f, 425f)
                lineTo(760f, 425f)
                lineTo(760f, 375f)
                lineTo(650f, 375f)
                lineTo(650f, 340f)
                lineTo(570f, 340f)
                lineTo(570f, 375f)
                lineTo(460f, 375f)
                lineTo(460f, 425f)
                lineTo(500f, 425f)
                lineTo(500f, 680f)
                close()
                moveTo(550f, 630f)
                lineTo(550f, 425f)
                lineTo(670f, 425f)
                lineTo(670f, 630f)
                lineTo(550f, 630f)
                close()
            }
        }.build()
        return _FolderDelete!!
    }

@Suppress("ObjectPropertyName")
private var _FolderDelete: ImageVector? = null
