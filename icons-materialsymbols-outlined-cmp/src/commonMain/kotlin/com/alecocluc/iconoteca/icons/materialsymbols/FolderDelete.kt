package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FolderDelete: ImageVector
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
                moveTo(550f, 680f)
                lineTo(670f, 680f)
                quadTo(690.83f, 680f, 705.42f, 665.42f)
                quadTo(720f, 650.83f, 720f, 630f)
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
                lineTo(500f, 630f)
                quadTo(500f, 650.83f, 514.58f, 665.42f)
                quadTo(529.17f, 680f, 550f, 680f)
                close()
                moveTo(550f, 425f)
                lineTo(670f, 425f)
                lineTo(670f, 630f)
                lineTo(550f, 630f)
                lineTo(550f, 425f)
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
                lineTo(880f, 740f)
                quadTo(880f, 763f, 861.5f, 781.5f)
                quadTo(843f, 800f, 820f, 800f)
                lineTo(140f, 800f)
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
            }
        }.build()
        return _FolderDelete!!
    }

@Suppress("ObjectPropertyName")
private var _FolderDelete: ImageVector? = null
