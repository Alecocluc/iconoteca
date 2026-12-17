package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Gavel: ImageVector
    get() {
        if (_Gavel != null) {
            return _Gavel!!
        }
        _Gavel = ImageVector.Builder(
            name = "Gavel",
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
                lineTo(640f, 780f)
                lineTo(640f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(382f, 628f)
                lineTo(160f, 406f)
                lineTo(230f, 334f)
                lineTo(454f, 556f)
                lineTo(382f, 628f)
                close()
                moveTo(636f, 374f)
                lineTo(414f, 150f)
                lineTo(486f, 80f)
                lineTo(708f, 302f)
                lineTo(636f, 374f)
                close()
                moveTo(838f, 800f)
                lineTo(302f, 264f)
                lineTo(344f, 222f)
                lineTo(880f, 758f)
                lineTo(838f, 800f)
                close()
            }
        }.build()
        return _Gavel!!
    }

@Suppress("ObjectPropertyName")
private var _Gavel: ImageVector? = null
