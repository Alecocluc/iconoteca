package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Csv: ImageVector
    get() {
        if (_Csv != null) {
            return _Csv!!
        }
        _Csv = ImageVector.Builder(
            name = "Csv",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(188f, 603f)
                lineTo(348f, 603f)
                lineTo(348f, 553f)
                lineTo(238f, 553f)
                lineTo(238f, 407f)
                lineTo(348f, 407f)
                lineTo(348f, 357f)
                lineTo(188f, 357f)
                lineTo(188f, 603f)
                close()
                moveTo(387f, 603f)
                lineTo(557f, 603f)
                lineTo(557f, 461f)
                lineTo(437f, 461f)
                lineTo(437f, 407f)
                lineTo(557f, 407f)
                lineTo(557f, 357f)
                lineTo(387f, 357f)
                lineTo(387f, 501f)
                lineTo(507f, 501f)
                lineTo(507f, 553f)
                lineTo(387f, 553f)
                lineTo(387f, 603f)
                close()
                moveTo(658f, 603f)
                lineTo(715f, 603f)
                lineTo(790f, 357f)
                lineTo(740f, 357f)
                lineTo(687f, 540f)
                lineTo(640f, 357f)
                lineTo(590f, 357f)
                lineTo(658f, 603f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _Csv!!
    }

@Suppress("ObjectPropertyName")
private var _Csv: ImageVector? = null
