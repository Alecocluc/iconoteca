package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TextFields: ImageVector
    get() {
        if (_TextFields != null) {
            return _TextFields!!
        }
        _TextFields = ImageVector.Builder(
            name = "TextFields",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(290f, 800f)
                lineTo(290f, 260f)
                lineTo(80f, 260f)
                lineTo(80f, 160f)
                lineTo(600f, 160f)
                lineTo(600f, 260f)
                lineTo(390f, 260f)
                lineTo(390f, 800f)
                lineTo(290f, 800f)
                close()
                moveTo(650f, 800f)
                lineTo(650f, 460f)
                lineTo(520f, 460f)
                lineTo(520f, 360f)
                lineTo(880f, 360f)
                lineTo(880f, 460f)
                lineTo(750f, 460f)
                lineTo(750f, 800f)
                lineTo(650f, 800f)
                close()
            }
        }.build()
        return _TextFields!!
    }

@Suppress("ObjectPropertyName")
private var _TextFields: ImageVector? = null
