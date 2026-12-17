package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ChangeHistory: ImageVector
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
                moveTo(80f, 800f)
                lineTo(481f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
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
