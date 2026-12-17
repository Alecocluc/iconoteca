package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TextFieldsAlt: ImageVector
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
                moveTo(80f, 840f)
                lineTo(80f, 780f)
                lineTo(880f, 780f)
                lineTo(880f, 840f)
                lineTo(80f, 840f)
                close()
                moveTo(780f, 680f)
                lineTo(780f, 120f)
                lineTo(820f, 120f)
                lineTo(820f, 680f)
                lineTo(780f, 680f)
                close()
                moveTo(160f, 680f)
                lineTo(380f, 120f)
                lineTo(460f, 120f)
                lineTo(680f, 680f)
                lineTo(605f, 680f)
                lineTo(548f, 529f)
                lineTo(292f, 529f)
                lineTo(235f, 680f)
                lineTo(160f, 680f)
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
