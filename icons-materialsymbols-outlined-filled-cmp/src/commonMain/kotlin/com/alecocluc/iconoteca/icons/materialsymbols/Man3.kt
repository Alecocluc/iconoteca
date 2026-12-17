package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Man3: ImageVector
    get() {
        if (_Man3 != null) {
            return _Man3!!
        }
        _Man3 = ImageVector.Builder(
            name = "Man3",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(420f, 890f)
                lineTo(420f, 610f)
                lineTo(340f, 610f)
                lineTo(340f, 357f)
                quadTo(340f, 332.25f, 357.63f, 314.62f)
                quadTo(375.25f, 297f, 400f, 297f)
                lineTo(560f, 297f)
                quadTo(584.75f, 297f, 602.38f, 314.62f)
                quadTo(620f, 332.25f, 620f, 357f)
                lineTo(620f, 610f)
                lineTo(540f, 610f)
                lineTo(540f, 890f)
                lineTo(420f, 890f)
                close()
                moveTo(480f, 246f)
                lineTo(397f, 163f)
                lineTo(480f, 80f)
                lineTo(563f, 163f)
                lineTo(480f, 246f)
                close()
            }
        }.build()
        return _Man3!!
    }

@Suppress("ObjectPropertyName")
private var _Man3: ImageVector? = null
