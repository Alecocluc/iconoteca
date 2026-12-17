package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HMobiledata: ImageVector
    get() {
        if (_HMobiledata != null) {
            return _HMobiledata!!
        }
        _HMobiledata = ImageVector.Builder(
            name = "HMobiledata",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 680f)
                lineTo(280f, 280f)
                lineTo(340f, 280f)
                lineTo(340f, 450f)
                lineTo(620f, 450f)
                lineTo(620f, 280f)
                lineTo(680f, 280f)
                lineTo(680f, 680f)
                lineTo(620f, 680f)
                lineTo(620f, 510f)
                lineTo(340f, 510f)
                lineTo(340f, 680f)
                lineTo(280f, 680f)
                close()
            }
        }.build()
        return _HMobiledata!!
    }

@Suppress("ObjectPropertyName")
private var _HMobiledata: ImageVector? = null
