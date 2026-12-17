package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.StackOff: ImageVector
    get() {
        if (_StackOff != null) {
            return _StackOff!!
        }
        _StackOff = ImageVector.Builder(
            name = "StackOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(880f, 794f)
                lineTo(820f, 734f)
                lineTo(820f, 380f)
                lineTo(466f, 380f)
                lineTo(406f, 320f)
                lineTo(820f, 320f)
                quadTo(844.75f, 320f, 862.38f, 337.62f)
                quadTo(880f, 355.25f, 880f, 380f)
                lineTo(880f, 794f)
                close()
                moveTo(580f, 260f)
                lineTo(580f, 140f)
                lineTo(226f, 140f)
                lineTo(166f, 80f)
                lineTo(580f, 80f)
                quadTo(604.75f, 80f, 622.38f, 97.62f)
                quadTo(640f, 115.25f, 640f, 140f)
                lineTo(640f, 260f)
                lineTo(580f, 260f)
                close()
                moveTo(643f, 557f)
                close()
                moveTo(380f, 820f)
                lineTo(734f, 820f)
                lineTo(380f, 466f)
                lineTo(380f, 820f)
                close()
                moveTo(837f, 923f)
                lineTo(794f, 880f)
                lineTo(380f, 880f)
                quadTo(354.5f, 880f, 337.25f, 862.75f)
                quadTo(320f, 845.5f, 320f, 820f)
                lineTo(320f, 406f)
                lineTo(140f, 226f)
                lineTo(140f, 580f)
                lineTo(260f, 580f)
                lineTo(260f, 640f)
                lineTo(140f, 640f)
                quadTo(114.5f, 640f, 97.25f, 622.75f)
                quadTo(80f, 605.5f, 80f, 580f)
                lineTo(80f, 166f)
                lineTo(37f, 123f)
                lineTo(80f, 80f)
                lineTo(880f, 880f)
                lineTo(837f, 923f)
                close()
                moveTo(557f, 643f)
                close()
            }
        }.build()
        return _StackOff!!
    }

@Suppress("ObjectPropertyName")
private var _StackOff: ImageVector? = null
