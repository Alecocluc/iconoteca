package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.StackGroup: ImageVector
    get() {
        if (_StackGroup != null) {
            return _StackGroup!!
        }
        _StackGroup = ImageVector.Builder(
            name = "StackGroup",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(380f, 880f)
                quadTo(355.25f, 880f, 337.63f, 862.37f)
                quadTo(320f, 844.75f, 320f, 820f)
                lineTo(320f, 640f)
                lineTo(140f, 640f)
                quadTo(115.25f, 640f, 97.63f, 622.37f)
                quadTo(80f, 604.75f, 80f, 580f)
                lineTo(80f, 140f)
                quadTo(80f, 115.25f, 97.63f, 97.62f)
                quadTo(115.25f, 80f, 140f, 80f)
                lineTo(580f, 80f)
                quadTo(604.75f, 80f, 622.38f, 97.62f)
                quadTo(640f, 115.25f, 640f, 140f)
                lineTo(640f, 320f)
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
                lineTo(640f, 380f)
                quadTo(615.25f, 380f, 597.63f, 362.37f)
                quadTo(580f, 344.75f, 580f, 320f)
                lineTo(580f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 580f)
                lineTo(320f, 580f)
                quadTo(344.75f, 580f, 362.38f, 597.62f)
                quadTo(380f, 615.25f, 380f, 640f)
                lineTo(380f, 820f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _StackGroup!!
    }

@Suppress("ObjectPropertyName")
private var _StackGroup: ImageVector? = null
