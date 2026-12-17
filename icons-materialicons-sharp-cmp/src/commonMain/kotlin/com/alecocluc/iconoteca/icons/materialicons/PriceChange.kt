package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.PriceChange: ImageVector
    get() {
        if (_PriceChange != null) {
            return _PriceChange!!
        }
        _PriceChange = ImageVector.Builder(
            name = "PriceChange",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(20f)
                verticalLineTo(4f)
                horizontalLineTo(2f)
                close()
                moveToRelative(10f, 6f)
                horizontalLineTo(8f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(1f)
                horizontalLineTo(8f)
                verticalLineToRelative(-1f)
                horizontalLineTo(6f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-1f)
                horizontalLineTo(6f)
                verticalLineTo(8f)
                horizontalLineToRelative(2f)
                verticalLineTo(7f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(4f, 6.25f)
                lineToRelative(-2f, -2f)
                horizontalLineToRelative(4f)
                lineToRelative(-2f, 2f)
                close()
                moveTo(14f, 10f)
                lineToRelative(2f, -2f)
                lineToRelative(2f, 2f)
                horizontalLineToRelative(-4f)
                close()
            }
        }.build()
        return _PriceChange!!
    }

@Suppress("ObjectPropertyName")
private var _PriceChange: ImageVector? = null
