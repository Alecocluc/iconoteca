package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Lists: ImageVector
    get() {
        if (_Lists != null) {
            return _Lists!!
        }
        _Lists = ImageVector.Builder(
            name = "Lists",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 627f)
                lineTo(253f, 627f)
                lineTo(253f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(313f, 800f)
                lineTo(313f, 627f)
                lineTo(880f, 627f)
                lineTo(880f, 800f)
                lineTo(313f, 800f)
                close()
                moveTo(80f, 567f)
                lineTo(80f, 393f)
                lineTo(253f, 393f)
                lineTo(253f, 567f)
                lineTo(80f, 567f)
                close()
                moveTo(313f, 567f)
                lineTo(313f, 393f)
                lineTo(880f, 393f)
                lineTo(880f, 567f)
                lineTo(313f, 567f)
                close()
                moveTo(80f, 333f)
                lineTo(80f, 160f)
                lineTo(253f, 160f)
                lineTo(253f, 333f)
                lineTo(80f, 333f)
                close()
                moveTo(313f, 333f)
                lineTo(313f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 333f)
                lineTo(313f, 333f)
                close()
            }
        }.build()
        return _Lists!!
    }

@Suppress("ObjectPropertyName")
private var _Lists: ImageVector? = null
