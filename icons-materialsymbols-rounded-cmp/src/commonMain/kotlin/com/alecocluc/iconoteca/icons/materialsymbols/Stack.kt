package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Stack: ImageVector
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
                moveTo(140f, 640f)
                quadTo(115.25f, 640f, 97.63f, 622.37f)
                quadTo(80f, 604.75f, 80f, 580f)
                lineTo(80f, 140f)
                quadTo(80f, 115.25f, 97.63f, 97.62f)
                quadTo(115.25f, 80f, 140f, 80f)
                lineTo(580f, 80f)
                quadTo(604.75f, 80f, 622.38f, 97.62f)
                quadTo(640f, 115.25f, 640f, 140f)
                lineTo(640f, 230f)
                quadTo(640f, 242.75f, 631.32f, 251.37f)
                quadTo(622.65f, 260f, 609.82f, 260f)
                quadTo(597f, 260f, 588.5f, 251.37f)
                quadTo(580f, 242.75f, 580f, 230f)
                lineTo(580f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 580f)
                lineTo(230f, 580f)
                quadTo(242.75f, 580f, 251.38f, 588.68f)
                quadTo(260f, 597.35f, 260f, 610.18f)
                quadTo(260f, 623f, 251.38f, 631.5f)
                quadTo(242.75f, 640f, 230f, 640f)
                lineTo(140f, 640f)
                close()
                moveTo(380f, 880f)
                quadTo(355.25f, 880f, 337.63f, 862.37f)
                quadTo(320f, 844.75f, 320f, 820f)
                lineTo(320f, 380f)
                quadTo(320f, 355.25f, 337.63f, 337.62f)
                quadTo(355.25f, 320f, 380f, 320f)
                lineTo(820f, 320f)
                quadTo(844.75f, 320f, 862.38f, 337.62f)
                quadTo(880f, 355.25f, 880f, 380f)
                lineTo(880f, 820f)
                quadTo(880f, 844.75f, 862.38f, 862.37f)
                quadTo(844.75f, 880f, 820f, 880f)
                lineTo(380f, 880f)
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
