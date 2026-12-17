package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Brick: ImageVector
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
                moveTo(80f, 800f)
                lineTo(80f, 326f)
                lineTo(203f, 326f)
                lineTo(203f, 160f)
                lineTo(428f, 160f)
                lineTo(428f, 326f)
                lineTo(532f, 326f)
                lineTo(532f, 160f)
                lineTo(757f, 160f)
                lineTo(757f, 326f)
                lineTo(880f, 326f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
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
