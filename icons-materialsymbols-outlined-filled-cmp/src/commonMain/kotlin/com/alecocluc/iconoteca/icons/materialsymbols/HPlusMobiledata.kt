package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HPlusMobiledata: ImageVector
    get() {
        if (_HPlusMobiledata != null) {
            return _HPlusMobiledata!!
        }
        _HPlusMobiledata = ImageVector.Builder(
            name = "HPlusMobiledata",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 680f)
                lineTo(160f, 280f)
                lineTo(220f, 280f)
                lineTo(220f, 450f)
                lineTo(492f, 450f)
                lineTo(492f, 280f)
                lineTo(552f, 280f)
                lineTo(552f, 680f)
                lineTo(492f, 680f)
                lineTo(492f, 510f)
                lineTo(220f, 510f)
                lineTo(220f, 680f)
                lineTo(160f, 680f)
                close()
                moveTo(735f, 595f)
                lineTo(735f, 510f)
                lineTo(650f, 510f)
                lineTo(650f, 450f)
                lineTo(735f, 450f)
                lineTo(735f, 365f)
                lineTo(795f, 365f)
                lineTo(795f, 450f)
                lineTo(880f, 450f)
                lineTo(880f, 510f)
                lineTo(795f, 510f)
                lineTo(795f, 595f)
                lineTo(735f, 595f)
                close()
            }
        }.build()
        return _HPlusMobiledata!!
    }

@Suppress("ObjectPropertyName")
private var _HPlusMobiledata: ImageVector? = null
