package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Brick: ImageVector
    get() {
        if (_Brick != null) {
            return _Brick!!
        }
        _Brick = ImageVector.Builder(
            name = "Brick",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 755f)
                lineTo(80f, 371f)
                quadTo(80f, 352.25f, 93.13f, 339.12f)
                quadTo(106.25f, 326f, 125f, 326f)
                lineTo(203f, 326f)
                lineTo(203f, 205f)
                quadTo(203f, 186.25f, 216.13f, 173.12f)
                quadTo(229.25f, 160f, 248f, 160f)
                lineTo(383f, 160f)
                quadTo(401.75f, 160f, 414.88f, 173.12f)
                quadTo(428f, 186.25f, 428f, 205f)
                lineTo(428f, 326f)
                lineTo(532f, 326f)
                lineTo(532f, 205f)
                quadTo(532f, 186.25f, 545.13f, 173.12f)
                quadTo(558.25f, 160f, 577f, 160f)
                lineTo(712f, 160f)
                quadTo(730.75f, 160f, 743.88f, 173.12f)
                quadTo(757f, 186.25f, 757f, 205f)
                lineTo(757f, 326f)
                lineTo(835f, 326f)
                quadTo(853.75f, 326f, 866.88f, 339.12f)
                quadTo(880f, 352.25f, 880f, 371f)
                lineTo(880f, 755f)
                quadTo(880f, 773.75f, 866.88f, 786.87f)
                quadTo(853.75f, 800f, 835f, 800f)
                lineTo(125f, 800f)
                quadTo(106.25f, 800f, 93.13f, 786.87f)
                quadTo(80f, 773.75f, 80f, 755f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 386f)
                lineTo(140f, 386f)
                lineTo(140f, 740f)
                close()
                moveTo(263f, 326f)
                lineTo(368f, 326f)
                lineTo(368f, 220f)
                lineTo(263f, 220f)
                lineTo(263f, 326f)
                close()
                moveTo(592f, 326f)
                lineTo(697f, 326f)
                lineTo(697f, 220f)
                lineTo(592f, 220f)
                lineTo(592f, 326f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(140f, 740f)
                close()
                moveTo(263f, 326f)
                lineTo(368f, 326f)
                lineTo(263f, 326f)
                close()
                moveTo(592f, 326f)
                lineTo(697f, 326f)
                lineTo(592f, 326f)
                close()
            }
        }.build()
        return _Brick!!
    }

@Suppress("ObjectPropertyName")
private var _Brick: ImageVector? = null
