package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Upload2: ImageVector
    get() {
        if (_Upload2 != null) {
            return _Upload2!!
        }
        _Upload2 = ImageVector.Builder(
            name = "Upload2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 880f)
                lineTo(160f, 820f)
                lineTo(800f, 820f)
                lineTo(800f, 880f)
                lineTo(160f, 880f)
                close()
                moveTo(360f, 720f)
                lineTo(360f, 440f)
                lineTo(199f, 440f)
                lineTo(480f, 80f)
                lineTo(760f, 440f)
                lineTo(600f, 440f)
                lineTo(600f, 720f)
                lineTo(360f, 720f)
                close()
                moveTo(420f, 660f)
                lineTo(540f, 660f)
                lineTo(540f, 363f)
                lineTo(624f, 363f)
                lineTo(480f, 178f)
                lineTo(336f, 363f)
                lineTo(420f, 363f)
                lineTo(420f, 660f)
                close()
                moveTo(480f, 363f)
                close()
            }
        }.build()
        return _Upload2!!
    }

@Suppress("ObjectPropertyName")
private var _Upload2: ImageVector? = null
