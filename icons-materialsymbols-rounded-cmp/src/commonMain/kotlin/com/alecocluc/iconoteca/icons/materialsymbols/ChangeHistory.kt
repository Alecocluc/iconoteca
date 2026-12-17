package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ChangeHistory: ImageVector
    get() {
        if (_ChangeHistory != null) {
            return _ChangeHistory!!
        }
        _ChangeHistory = ImageVector.Builder(
            name = "ChangeHistory",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(134f, 800f)
                quadTo(116f, 800f, 107.5f, 784.5f)
                quadTo(99f, 769f, 109f, 754f)
                lineTo(456f, 201f)
                quadTo(465f, 187f, 481f, 187f)
                quadTo(497f, 187f, 506f, 201f)
                lineTo(851f, 754f)
                quadTo(860f, 769f, 852f, 784.5f)
                quadTo(844f, 800f, 826f, 800f)
                lineTo(134f, 800f)
                close()
                moveTo(187f, 740f)
                lineTo(773f, 740f)
                lineTo(481f, 275f)
                lineTo(187f, 740f)
                close()
                moveTo(480f, 507f)
                close()
            }
        }.build()
        return _ChangeHistory!!
    }

@Suppress("ObjectPropertyName")
private var _ChangeHistory: ImageVector? = null
