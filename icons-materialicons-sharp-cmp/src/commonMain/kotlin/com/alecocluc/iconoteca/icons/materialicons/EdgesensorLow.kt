package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.EdgesensorLow: ImageVector
    get() {
        if (_EdgesensorLow != null) {
            return _EdgesensorLow!!
        }
        _EdgesensorLow = ImageVector.Builder(
            name = "EdgesensorLow",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 7f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(7f)
                horizontalLineTo(2f)
                verticalLineTo(7f)
                close()
                moveToRelative(18f, 3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-7f)
                close()
                moveTo(6f, 2f)
                verticalLineToRelative(20f)
                horizontalLineToRelative(12f)
                verticalLineTo(2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(10f, 15f)
                horizontalLineTo(8f)
                verticalLineTo(7f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(10f)
                close()
            }
        }.build()
        return _EdgesensorLow!!
    }

@Suppress("ObjectPropertyName")
private var _EdgesensorLow: ImageVector? = null
