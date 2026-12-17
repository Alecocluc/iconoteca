package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.PropaneTank: ImageVector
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
                moveTo(160f, 540f)
                lineTo(160f, 400f)
                quadTo(160f, 343f, 194f, 301f)
                quadTo(228f, 259f, 280f, 245f)
                lineTo(280f, 80f)
                lineTo(680f, 80f)
                lineTo(680f, 245f)
                quadTo(732f, 259f, 766f, 301f)
                quadTo(800f, 343f, 800f, 400f)
                lineTo(800f, 540f)
                lineTo(160f, 540f)
                close()
                moveTo(320f, 880f)
                quadTo(254f, 880f, 207f, 833f)
                quadTo(160f, 786f, 160f, 720f)
                lineTo(160f, 600f)
                lineTo(800f, 600f)
                lineTo(800f, 720f)
                quadTo(800f, 786f, 753f, 833f)
                quadTo(706f, 880f, 640f, 880f)
                lineTo(320f, 880f)
                close()
                moveTo(340f, 240f)
                lineTo(440f, 240f)
                lineTo(440f, 200f)
                lineTo(520f, 200f)
                lineTo(520f, 240f)
                lineTo(620f, 240f)
                lineTo(620f, 140f)
                lineTo(340f, 140f)
                lineTo(340f, 240f)
                close()
            }
        }.build()
        return _PropaneTank!!
    }

@Suppress("ObjectPropertyName")
private var _PropaneTank: ImageVector? = null
