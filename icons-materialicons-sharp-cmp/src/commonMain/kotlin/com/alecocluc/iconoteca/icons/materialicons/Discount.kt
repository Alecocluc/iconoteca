package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Discount: ImageVector
    get() {
        if (_Discount != null) {
            return _Discount!!
        }
        _Discount = ImageVector.Builder(
            name = "Discount",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.79f, 21f)
                lineTo(3f, 11.21f)
                verticalLineToRelative(2.83f)
                lineToRelative(9.79f, 9.79f)
                lineToRelative(9.04f, -9.04f)
                lineToRelative(-1.42f, -1.41f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(3f, 9.04f)
                lineToRelative(9.79f, 9.79f)
                lineToRelative(9.04f, -9.04f)
                lineTo(12.04f, 0f)
                horizontalLineTo(3f)
                verticalLineToRelative(9.04f)
                close()
                moveTo(7.25f, 3f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
            }
        }.build()
        return _Discount!!
    }

@Suppress("ObjectPropertyName")
private var _Discount: ImageVector? = null
