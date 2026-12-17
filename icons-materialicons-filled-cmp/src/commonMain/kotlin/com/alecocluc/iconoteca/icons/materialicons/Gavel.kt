package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Gavel: ImageVector
    get() {
        if (_Gavel != null) {
            return _Gavel!!
        }
        _Gavel = ImageVector.Builder(
            name = "Gavel",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(5.25f, 8.069f)
                lineToRelative(2.83f, -2.827f)
                lineToRelative(14.134f, 14.15f)
                lineToRelative(-2.83f, 2.827f)
                close()
                moveToRelative(4.236f, -4.242f)
                lineTo(12.314f, 0.998f)
                lineToRelative(5.657f, 5.656f)
                lineToRelative(-2.828f, 2.83f)
                close()
                moveTo(0.999f, 12.315f)
                lineToRelative(2.828f, -2.829f)
                lineToRelative(5.657f, 5.657f)
                lineToRelative(-2.828f, 2.828f)
                close()
                moveTo(1f, 21f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(2f)
                horizontalLineTo(1f)
                close()
            }
        }.build()
        return _Gavel!!
    }

@Suppress("ObjectPropertyName")
private var _Gavel: ImageVector? = null
