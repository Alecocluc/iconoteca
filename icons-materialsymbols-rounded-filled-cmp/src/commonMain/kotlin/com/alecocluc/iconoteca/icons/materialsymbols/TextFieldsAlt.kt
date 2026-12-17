package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TextFieldsAlt: ImageVector
    get() {
        if (_TextFieldsAlt != null) {
            return _TextFieldsAlt!!
        }
        _TextFieldsAlt = ImageVector.Builder(
            name = "TextFieldsAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(110f, 780f)
                lineTo(850f, 780f)
                quadTo(863f, 780f, 871.5f, 788.5f)
                quadTo(880f, 797f, 880f, 810f)
                quadTo(880f, 823f, 871.5f, 831.5f)
                quadTo(863f, 840f, 850f, 840f)
                lineTo(110f, 840f)
                quadTo(97f, 840f, 88.5f, 831.5f)
                quadTo(80f, 823f, 80f, 810f)
                quadTo(80f, 797f, 88.5f, 788.5f)
                quadTo(97f, 780f, 110f, 780f)
                close()
                moveTo(780f, 660f)
                lineTo(780f, 140f)
                quadTo(780f, 132f, 786f, 126f)
                quadTo(792f, 120f, 800f, 120f)
                quadTo(808f, 120f, 814f, 126f)
                quadTo(820f, 132f, 820f, 140f)
                lineTo(820f, 660f)
                quadTo(820f, 668f, 814f, 674f)
                quadTo(808f, 680f, 800f, 680f)
                quadTo(792f, 680f, 786f, 674f)
                quadTo(780f, 668f, 780f, 660f)
                close()
                moveTo(292f, 529f)
                lineTo(243f, 658f)
                quadTo(239f, 668f, 230.5f, 674f)
                quadTo(222f, 680f, 211f, 680f)
                quadTo(192f, 680f, 182f, 664.5f)
                quadTo(172f, 649f, 179f, 632f)
                lineTo(371f, 144f)
                quadTo(376f, 133f, 385f, 126.5f)
                quadTo(394f, 120f, 405f, 120f)
                lineTo(435f, 120f)
                quadTo(446f, 120f, 455f, 126.5f)
                quadTo(464f, 133f, 469f, 144f)
                lineTo(661f, 633f)
                quadTo(668f, 650f, 657.5f, 665f)
                quadTo(647f, 680f, 629f, 680f)
                quadTo(618f, 680f, 609f, 674f)
                quadTo(600f, 668f, 596f, 657f)
                lineTo(548f, 529f)
                lineTo(292f, 529f)
                close()
                moveTo(316f, 466f)
                lineTo(524f, 466f)
                lineTo(422f, 195f)
                lineTo(418f, 195f)
                lineTo(316f, 466f)
                close()
            }
        }.build()
        return _TextFieldsAlt!!
    }

@Suppress("ObjectPropertyName")
private var _TextFieldsAlt: ImageVector? = null
