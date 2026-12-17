package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Warehouse: ImageVector
    get() {
        if (_Warehouse != null) {
            return _Warehouse!!
        }
        _Warehouse = ImageVector.Builder(
            name = "Warehouse",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 8.35f)
                verticalLineTo(19f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-8f)
                horizontalLineTo(6f)
                verticalLineToRelative(8f)
                horizontalLineTo(4f)
                verticalLineTo(8.35f)
                lineToRelative(8f, -3.2f)
                lineToRelative(8f, 3.2f)
                close()
                moveTo(22f, 21f)
                verticalLineTo(7f)
                lineTo(12f, 3f)
                lineTo(2f, 7f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(-11f, -2f)
                horizontalLineTo(9f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(2f, -3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(2f, 3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2f)
                close()
            }
        }.build()
        return _Warehouse!!
    }

@Suppress("ObjectPropertyName")
private var _Warehouse: ImageVector? = null
