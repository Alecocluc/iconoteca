package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.KeyboardTab: ImageVector
    get() {
        if (_KeyboardTab != null) {
            return _KeyboardTab!!
        }
        _KeyboardTab = ImageVector.Builder(
            name = "KeyboardTab",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(820f, 720f)
                lineTo(820f, 240f)
                lineTo(880f, 240f)
                lineTo(880f, 720f)
                lineTo(820f, 720f)
                close()
                moveTo(480f, 721f)
                lineTo(437f, 679f)
                lineTo(606f, 510f)
                lineTo(80f, 510f)
                lineTo(80f, 450f)
                lineTo(606f, 450f)
                lineTo(438f, 281f)
                lineTo(480f, 239f)
                lineTo(721f, 480f)
                lineTo(480f, 721f)
                close()
            }
        }.build()
        return _KeyboardTab!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardTab: ImageVector? = null
