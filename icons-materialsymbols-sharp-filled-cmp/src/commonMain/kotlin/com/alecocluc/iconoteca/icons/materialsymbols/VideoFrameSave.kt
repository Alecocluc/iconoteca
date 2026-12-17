package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.VideoFrameSave: ImageVector
    get() {
        if (_VideoFrameSave != null) {
            return _VideoFrameSave!!
        }
        _VideoFrameSave = ImageVector.Builder(
            name = "VideoFrameSave",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(820f, 390f)
                lineTo(820f, 220f)
                lineTo(650f, 220f)
                lineTo(650f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 390f)
                lineTo(820f, 390f)
                close()
                moveTo(80f, 390f)
                lineTo(80f, 160f)
                lineTo(310f, 160f)
                lineTo(310f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 390f)
                lineTo(80f, 390f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 570f)
                lineTo(140f, 570f)
                lineTo(140f, 740f)
                lineTo(310f, 740f)
                lineTo(310f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(383f, 650f)
                lineTo(383f, 310f)
                lineTo(650f, 480f)
                lineTo(383f, 650f)
                close()
                moveTo(612f, 960f)
                lineTo(612f, 900f)
                lineTo(932f, 900f)
                lineTo(932f, 960f)
                lineTo(612f, 960f)
                close()
                moveTo(769f, 840f)
                lineTo(613f, 683f)
                lineTo(655f, 641f)
                lineTo(740f, 725f)
                lineTo(740f, 526f)
                lineTo(800f, 526f)
                lineTo(800f, 725f)
                lineTo(885f, 641f)
                lineTo(927f, 683f)
                lineTo(769f, 840f)
                close()
            }
        }.build()
        return _VideoFrameSave!!
    }

@Suppress("ObjectPropertyName")
private var _VideoFrameSave: ImageVector? = null
