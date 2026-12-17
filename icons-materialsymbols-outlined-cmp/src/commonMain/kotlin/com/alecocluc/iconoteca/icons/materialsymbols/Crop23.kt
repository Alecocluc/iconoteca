package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Crop23: ImageVector
    get() {
        if (_Crop23 != null) {
            return _Crop23!!
        }
        _Crop23 = ImageVector.Builder(
            name = "Crop23",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(300f, 880f)
                quadTo(276f, 880f, 258f, 862f)
                quadTo(240f, 844f, 240f, 820f)
                lineTo(240f, 140f)
                quadTo(240f, 116f, 258f, 98f)
                quadTo(276f, 80f, 300f, 80f)
                lineTo(660f, 80f)
                quadTo(684f, 80f, 702f, 98f)
                quadTo(720f, 116f, 720f, 140f)
                lineTo(720f, 820f)
                quadTo(720f, 844f, 702f, 862f)
                quadTo(684f, 880f, 660f, 880f)
                lineTo(300f, 880f)
                close()
                moveTo(300f, 820f)
                lineTo(660f, 820f)
                lineTo(660f, 140f)
                lineTo(300f, 140f)
                lineTo(300f, 820f)
                close()
                moveTo(300f, 820f)
                lineTo(300f, 140f)
                lineTo(300f, 820f)
                close()
            }
        }.build()
        return _Crop23!!
    }

@Suppress("ObjectPropertyName")
private var _Crop23: ImageVector? = null
