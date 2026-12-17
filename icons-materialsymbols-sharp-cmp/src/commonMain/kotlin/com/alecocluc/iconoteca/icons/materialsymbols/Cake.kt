package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Cake: ImageVector
    get() {
        if (_Cake != null) {
            return _Cake!!
        }
        _Cake = ImageVector.Builder(
            name = "Cake",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 880f)
                lineTo(120f, 561f)
                lineTo(207f, 561f)
                lineTo(207f, 319f)
                lineTo(450f, 319f)
                lineTo(450f, 255f)
                quadTo(430f, 241f, 419.5f, 224.47f)
                quadTo(409f, 207.93f, 409f, 184.59f)
                quadTo(409f, 170f, 414.5f, 156.5f)
                quadTo(420f, 143f, 430f, 133f)
                lineTo(480f, 80f)
                lineTo(530f, 133f)
                quadTo(540f, 143f, 546f, 156.5f)
                quadTo(552f, 170f, 552f, 184.59f)
                quadTo(552f, 207.93f, 541f, 224.47f)
                quadTo(530f, 241f, 510f, 255f)
                lineTo(510f, 319f)
                lineTo(753f, 319f)
                lineTo(753f, 561f)
                lineTo(840f, 561f)
                lineTo(840f, 880f)
                lineTo(120f, 880f)
                close()
                moveTo(267f, 561f)
                lineTo(693f, 561f)
                lineTo(693f, 379f)
                lineTo(267f, 379f)
                lineTo(267f, 561f)
                close()
                moveTo(180f, 820f)
                lineTo(780f, 820f)
                lineTo(780f, 621f)
                lineTo(180f, 621f)
                lineTo(180f, 820f)
                close()
                moveTo(267f, 561f)
                lineTo(693f, 561f)
                lineTo(267f, 561f)
                close()
                moveTo(180f, 820f)
                lineTo(780f, 820f)
                lineTo(180f, 820f)
                close()
                moveTo(780f, 561f)
                lineTo(180f, 561f)
                lineTo(780f, 561f)
                close()
            }
        }.build()
        return _Cake!!
    }

@Suppress("ObjectPropertyName")
private var _Cake: ImageVector? = null
