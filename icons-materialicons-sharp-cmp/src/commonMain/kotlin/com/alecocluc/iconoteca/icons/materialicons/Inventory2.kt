package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Inventory2: ImageVector
    get() {
        if (_Inventory2 != null) {
            return _Inventory2!!
        }
        _Inventory2 = ImageVector.Builder(
            name = "Inventory2",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 2f)
                verticalLineToRelative(6.7f)
                horizontalLineToRelative(1f)
                verticalLineTo(22f)
                horizontalLineToRelative(18f)
                verticalLineTo(8.7f)
                horizontalLineToRelative(1f)
                verticalLineTo(2f)
                horizontalLineTo(2f)
                close()
                moveToRelative(13f, 12f)
                horizontalLineTo(9f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(5f, -7f)
                horizontalLineTo(4f)
                verticalLineTo(4f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(3f)
                close()
            }
        }.build()
        return _Inventory2!!
    }

@Suppress("ObjectPropertyName")
private var _Inventory2: ImageVector? = null
