package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FilmReel: ImageVector
    get() {
        if (_FilmReel != null) {
            return _FilmReel!!
        }
        _FilmReel = ImageVector.Builder(
            name = "FilmReel",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 218f)
                horizontalLineTo(176f)
                arcToRelative(102f, 102f, 0f, true, false, -48f, 12f)
                horizontalLineToRelative(96f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(38f, 128f)
                arcToRelative(90f, 90f, 0f, true, true, 90f, 90f)
                arcTo(90.1f, 90.1f, 0f, false, true, 38f, 128f)
                close()
                moveToRelative(90f, -26f)
                arcToRelative(22f, 22f, 0f, true, false, -22f, -22f)
                arcTo(22f, 22f, 0f, false, false, 128f, 102f)
                close()
                moveToRelative(0f, -32f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, 10f)
                arcTo(10f, 10f, 0f, false, true, 128f, 70f)
                close()
                moveToRelative(22f, 106f)
                arcToRelative(22f, 22f, 0f, true, false, -22f, 22f)
                arcTo(22f, 22f, 0f, false, false, 150f, 176f)
                close()
                moveToRelative(-32f, 0f)
                arcToRelative(10f, 10f, 0f, true, true, 10f, 10f)
                arcTo(10f, 10f, 0f, false, true, 118f, 176f)
                close()
                moveToRelative(58f, -26f)
                arcToRelative(22f, 22f, 0f, true, false, -22f, -22f)
                arcTo(22f, 22f, 0f, false, false, 176f, 150f)
                close()
                moveToRelative(0f, -32f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, 10f)
                arcTo(10f, 10f, 0f, false, true, 176f, 118f)
                close()
                moveTo(80f, 106f)
                arcToRelative(22f, 22f, 0f, true, false, 22f, 22f)
                arcTo(22f, 22f, 0f, false, false, 80f, 106f)
                close()
                moveToRelative(0f, 32f)
                arcToRelative(10f, 10f, 0f, true, true, 10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 80f, 138f)
                close()
            }
        }.build()
        return _FilmReel!!
    }

@Suppress("ObjectPropertyName")
private var _FilmReel: ImageVector? = null
