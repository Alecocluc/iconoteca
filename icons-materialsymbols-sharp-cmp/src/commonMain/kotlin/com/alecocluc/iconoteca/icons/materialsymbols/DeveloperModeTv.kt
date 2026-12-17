package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.DeveloperModeTv: ImageVector
    get() {
        if (_DeveloperModeTv != null) {
            return _DeveloperModeTv!!
        }
        _DeveloperModeTv = ImageVector.Builder(
            name = "DeveloperModeTv",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 267f)
                lineTo(80f, 120f)
                lineTo(880f, 120f)
                lineTo(880f, 267f)
                lineTo(820f, 267f)
                lineTo(820f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 267f)
                lineTo(80f, 267f)
                close()
                moveTo(330f, 840f)
                lineTo(330f, 760f)
                lineTo(80f, 760f)
                lineTo(80f, 607f)
                lineTo(140f, 607f)
                lineTo(140f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 607f)
                lineTo(880f, 607f)
                lineTo(880f, 760f)
                lineTo(630f, 760f)
                lineTo(630f, 840f)
                lineTo(330f, 840f)
                close()
                moveTo(480f, 437f)
                close()
                moveTo(164f, 440f)
                lineTo(282f, 322f)
                lineTo(240f, 280f)
                lineTo(80f, 440f)
                lineTo(240f, 600f)
                lineTo(282f, 558f)
                lineTo(164f, 440f)
                close()
                moveTo(796f, 440f)
                lineTo(678f, 558f)
                lineTo(720f, 600f)
                lineTo(880f, 440f)
                lineTo(720f, 280f)
                lineTo(678f, 322f)
                lineTo(796f, 440f)
                close()
            }
        }.build()
        return _DeveloperModeTv!!
    }

@Suppress("ObjectPropertyName")
private var _DeveloperModeTv: ImageVector? = null
