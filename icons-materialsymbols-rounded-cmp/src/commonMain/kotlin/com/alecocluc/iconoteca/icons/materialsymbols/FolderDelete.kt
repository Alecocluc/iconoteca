package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.FolderDelete: ImageVector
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
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 781.5f)
                quadTo(80f, 763f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 197f, 98f, 178.5f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(396f, 160f)
                quadTo(408.44f, 160f, 419.72f, 165f)
                quadTo(431f, 170f, 439.09f, 178.09f)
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
                moveTo(550f, 680f)
                lineTo(670f, 680f)
                quadTo(690.83f, 680f, 705.42f, 665.42f)
                quadTo(720f, 650.83f, 720f, 630f)
                lineTo(720f, 425f)
                lineTo(735f, 425f)
                quadTo(745.83f, 425f, 752.92f, 417.88f)
                quadTo(760f, 410.77f, 760f, 399.88f)
                quadTo(760f, 389f, 752.92f, 382f)
                quadTo(745.83f, 375f, 735f, 375f)
                lineTo(650f, 375f)
                lineTo(650f, 355f)
                quadTo(650f, 349f, 645.5f, 344.5f)
                quadTo(641f, 340f, 635f, 340f)
                lineTo(585f, 340f)
                quadTo(579f, 340f, 574.5f, 344.5f)
                quadTo(570f, 349f, 570f, 355f)
                lineTo(570f, 375f)
                lineTo(485f, 375f)
                quadTo(474.17f, 375f, 467.08f, 382.12f)
                quadTo(460f, 389.23f, 460f, 400.12f)
                quadTo(460f, 411f, 467.08f, 418f)
                quadTo(474.17f, 425f, 485f, 425f)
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
            }
        }.build()
        return _FolderDelete!!
    }

@Suppress("ObjectPropertyName")
private var _FolderDelete: ImageVector? = null
