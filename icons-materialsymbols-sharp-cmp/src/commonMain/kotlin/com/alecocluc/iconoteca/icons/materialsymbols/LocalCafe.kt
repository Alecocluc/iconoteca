package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.LocalCafe: ImageVector
    get() {
        if (_LocalCafe != null) {
            return _LocalCafe!!
        }
        _LocalCafe = ImageVector.Builder(
            name = "LocalCafe",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 840f)
                lineTo(160f, 780f)
                lineTo(800f, 780f)
                lineTo(800f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(160f, 700f)
                lineTo(160f, 120f)
                lineTo(880f, 120f)
                lineTo(880f, 400f)
                lineTo(724f, 400f)
                lineTo(724f, 700f)
                lineTo(160f, 700f)
                close()
                moveTo(220f, 640f)
                lineTo(664f, 640f)
                lineTo(664f, 180f)
                lineTo(220f, 180f)
                lineTo(220f, 640f)
                close()
                moveTo(724f, 340f)
                lineTo(820f, 340f)
                lineTo(820f, 180f)
                lineTo(724f, 180f)
                lineTo(724f, 340f)
                close()
                moveTo(220f, 640f)
                lineTo(664f, 640f)
                lineTo(220f, 640f)
                close()
            }
        }.build()
        return _LocalCafe!!
    }

@Suppress("ObjectPropertyName")
private var _LocalCafe: ImageVector? = null
