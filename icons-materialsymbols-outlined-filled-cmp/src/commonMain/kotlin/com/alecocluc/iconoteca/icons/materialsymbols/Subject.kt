package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Subject: ImageVector
    get() {
        if (_Subject != null) {
            return _Subject!!
        }
        _Subject = ImageVector.Builder(
            name = "Subject",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 760f)
                lineTo(160f, 700f)
                lineTo(546f, 700f)
                lineTo(546f, 760f)
                lineTo(160f, 760f)
                close()
                moveTo(160f, 593f)
                lineTo(160f, 533f)
                lineTo(800f, 533f)
                lineTo(800f, 593f)
                lineTo(160f, 593f)
                close()
                moveTo(160f, 427f)
                lineTo(160f, 367f)
                lineTo(800f, 367f)
                lineTo(800f, 427f)
                lineTo(160f, 427f)
                close()
                moveTo(160f, 260f)
                lineTo(160f, 200f)
                lineTo(800f, 200f)
                lineTo(800f, 260f)
                lineTo(160f, 260f)
                close()
            }
        }.build()
        return _Subject!!
    }

@Suppress("ObjectPropertyName")
private var _Subject: ImageVector? = null
