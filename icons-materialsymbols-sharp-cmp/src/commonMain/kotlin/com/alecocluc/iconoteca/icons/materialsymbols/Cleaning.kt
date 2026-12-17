package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Cleaning: ImageVector
    get() {
        if (_Cleaning != null) {
            return _Cleaning!!
        }
        _Cleaning = ImageVector.Builder(
            name = "Cleaning",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(373f, 280f)
                lineTo(418f, 175f)
                lineTo(418f, 140f)
                lineTo(360f, 140f)
                lineTo(360f, 80f)
                lineTo(640f, 80f)
                lineTo(640f, 155f)
                lineTo(600f, 235f)
                lineTo(493f, 235f)
                lineTo(493f, 190f)
                lineTo(408f, 280f)
                lineTo(373f, 280f)
                close()
                moveTo(320f, 880f)
                lineTo(320f, 587f)
                lineTo(493f, 275f)
                lineTo(640f, 275f)
                lineTo(640f, 880f)
                lineTo(320f, 880f)
                close()
                moveTo(380f, 820f)
                lineTo(580f, 820f)
                lineTo(580f, 335f)
                lineTo(528f, 335f)
                lineTo(380f, 602f)
                lineTo(380f, 820f)
                close()
                moveTo(380f, 820f)
                lineTo(580f, 820f)
                lineTo(380f, 820f)
                close()
            }
        }.build()
        return _Cleaning!!
    }

@Suppress("ObjectPropertyName")
private var _Cleaning: ImageVector? = null
