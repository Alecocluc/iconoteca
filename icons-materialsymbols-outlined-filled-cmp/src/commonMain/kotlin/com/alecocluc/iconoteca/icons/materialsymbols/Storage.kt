package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Storage: ImageVector
    get() {
        if (_Storage != null) {
            return _Storage!!
        }
        _Storage = ImageVector.Builder(
            name = "Storage",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 800f)
                lineTo(120f, 652f)
                lineTo(840f, 652f)
                lineTo(840f, 800f)
                lineTo(120f, 800f)
                close()
                moveTo(180f, 762f)
                lineTo(252f, 762f)
                lineTo(252f, 690f)
                lineTo(180f, 690f)
                lineTo(180f, 762f)
                close()
                moveTo(120f, 308f)
                lineTo(120f, 160f)
                lineTo(840f, 160f)
                lineTo(840f, 308f)
                lineTo(120f, 308f)
                close()
                moveTo(180f, 270f)
                lineTo(252f, 270f)
                lineTo(252f, 198f)
                lineTo(180f, 198f)
                lineTo(180f, 270f)
                close()
                moveTo(120f, 554f)
                lineTo(120f, 406f)
                lineTo(840f, 406f)
                lineTo(840f, 554f)
                lineTo(120f, 554f)
                close()
                moveTo(180f, 516f)
                lineTo(252f, 516f)
                lineTo(252f, 444f)
                lineTo(180f, 444f)
                lineTo(180f, 516f)
                close()
            }
        }.build()
        return _Storage!!
    }

@Suppress("ObjectPropertyName")
private var _Storage: ImageVector? = null
