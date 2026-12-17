package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Stack: ImageVector
    get() {
        if (_Stack != null) {
            return _Stack!!
        }
        _Stack = ImageVector.Builder(
            name = "Stack",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 580f)
                lineTo(260f, 640f)
                lineTo(80f, 640f)
                lineTo(80f, 80f)
                lineTo(640f, 80f)
                lineTo(640f, 260f)
                lineTo(580f, 260f)
                lineTo(580f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 580f)
                lineTo(260f, 580f)
                close()
                moveTo(320f, 880f)
                lineTo(320f, 320f)
                lineTo(880f, 320f)
                lineTo(880f, 880f)
                lineTo(320f, 880f)
                close()
                moveTo(380f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 380f)
                lineTo(380f, 380f)
                lineTo(380f, 820f)
                close()
                moveTo(600f, 600f)
                close()
            }
        }.build()
        return _Stack!!
    }

@Suppress("ObjectPropertyName")
private var _Stack: ImageVector? = null
