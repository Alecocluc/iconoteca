package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.PropaneTank: ImageVector
    get() {
        if (_PropaneTank != null) {
            return _PropaneTank!!
        }
        _PropaneTank = ImageVector.Builder(
            name = "PropaneTank",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 880f)
                quadTo(254f, 880f, 207f, 833f)
                quadTo(160f, 786f, 160f, 720f)
                lineTo(160f, 400f)
                quadTo(160f, 343f, 194f, 301f)
                quadTo(228f, 259f, 280f, 245f)
                lineTo(280f, 80f)
                lineTo(680f, 80f)
                lineTo(680f, 245f)
                quadTo(732f, 259f, 766f, 301f)
                quadTo(800f, 343f, 800f, 400f)
                lineTo(800f, 720f)
                quadTo(800f, 786f, 753f, 833f)
                quadTo(706f, 880f, 640f, 880f)
                lineTo(320f, 880f)
                close()
                moveTo(220f, 540f)
                lineTo(740f, 540f)
                lineTo(740f, 400f)
                quadTo(740f, 358f, 711f, 329f)
                quadTo(682f, 300f, 640f, 300f)
                lineTo(320f, 300f)
                quadTo(278f, 300f, 249f, 329f)
                quadTo(220f, 358f, 220f, 400f)
                lineTo(220f, 540f)
                close()
                moveTo(320f, 820f)
                lineTo(640f, 820f)
                quadTo(682f, 820f, 711f, 791f)
                quadTo(740f, 762f, 740f, 720f)
                lineTo(740f, 600f)
                lineTo(220f, 600f)
                lineTo(220f, 720f)
                quadTo(220f, 762f, 249f, 791f)
                quadTo(278f, 820f, 320f, 820f)
                close()
                moveTo(480f, 540f)
                close()
                moveTo(480f, 600f)
                close()
                moveTo(480f, 570f)
                close()
                moveTo(520f, 240f)
                lineTo(620f, 240f)
                lineTo(620f, 140f)
                lineTo(340f, 140f)
                lineTo(340f, 240f)
                lineTo(440f, 240f)
                lineTo(440f, 200f)
                lineTo(520f, 200f)
                lineTo(520f, 240f)
                close()
            }
        }.build()
        return _PropaneTank!!
    }

@Suppress("ObjectPropertyName")
private var _PropaneTank: ImageVector? = null
