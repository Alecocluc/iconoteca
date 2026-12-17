package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FlexNoWrap: ImageVector
    get() {
        if (_FlexNoWrap != null) {
            return _FlexNoWrap!!
        }
        _FlexNoWrap = ImageVector.Builder(
            name = "FlexNoWrap",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 680f)
                lineTo(40f, 280f)
                lineTo(280f, 280f)
                lineTo(280f, 680f)
                lineTo(40f, 680f)
                close()
                moveTo(360f, 680f)
                lineTo(360f, 280f)
                lineTo(600f, 280f)
                lineTo(600f, 680f)
                lineTo(360f, 680f)
                close()
                moveTo(680f, 680f)
                lineTo(680f, 280f)
                lineTo(920f, 280f)
                lineTo(920f, 680f)
                lineTo(680f, 680f)
                close()
                moveTo(100f, 620f)
                lineTo(220f, 620f)
                lineTo(220f, 340f)
                lineTo(100f, 340f)
                lineTo(100f, 620f)
                close()
                moveTo(740f, 620f)
                lineTo(860f, 620f)
                lineTo(860f, 340f)
                lineTo(740f, 340f)
                lineTo(740f, 620f)
                close()
            }
        }.build()
        return _FlexNoWrap!!
    }

@Suppress("ObjectPropertyName")
private var _FlexNoWrap: ImageVector? = null
