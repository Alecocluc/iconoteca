package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.HMobiledata: ImageVector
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
                moveTo(340f, 510f)
                lineTo(340f, 650f)
                quadTo(340f, 662.75f, 331.32f, 671.37f)
                quadTo(322.65f, 680f, 309.82f, 680f)
                quadTo(297f, 680f, 288.5f, 671.37f)
                quadTo(280f, 662.75f, 280f, 650f)
                lineTo(280f, 310f)
                quadTo(280f, 297.25f, 288.68f, 288.62f)
                quadTo(297.35f, 280f, 310.18f, 280f)
                quadTo(323f, 280f, 331.5f, 288.62f)
                quadTo(340f, 297.25f, 340f, 310f)
                lineTo(340f, 450f)
                lineTo(620f, 450f)
                lineTo(620f, 310f)
                quadTo(620f, 297.25f, 628.68f, 288.62f)
                quadTo(637.35f, 280f, 650.18f, 280f)
                quadTo(663f, 280f, 671.5f, 288.62f)
                quadTo(680f, 297.25f, 680f, 310f)
                lineTo(680f, 650f)
                quadTo(680f, 662.75f, 671.32f, 671.37f)
                quadTo(662.65f, 680f, 649.82f, 680f)
                quadTo(637f, 680f, 628.5f, 671.37f)
                quadTo(620f, 662.75f, 620f, 650f)
                lineTo(620f, 510f)
                lineTo(340f, 510f)
                close()
            }
        }.build()
        return _HMobiledata!!
    }

@Suppress("ObjectPropertyName")
private var _HMobiledata: ImageVector? = null
