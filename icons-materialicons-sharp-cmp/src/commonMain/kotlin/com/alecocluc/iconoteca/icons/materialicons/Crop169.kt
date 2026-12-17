package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Crop169: ImageVector
    get() {
        if (_Crop169 != null) {
            return _Crop169!!
        }
        _Crop169 = ImageVector.Builder(
            name = "Crop169",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 7f)
                horizontalLineTo(3f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(18f)
                verticalLineTo(7f)
                close()
                moveToRelative(-2f, 8f)
                horizontalLineTo(5f)
                verticalLineTo(9f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(6f)
                close()
            }
        }.build()
        return _Crop169!!
    }

@Suppress("ObjectPropertyName")
private var _Crop169: ImageVector? = null
