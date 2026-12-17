package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.PresentToAll: ImageVector
    get() {
        if (_PresentToAll != null) {
            return _PresentToAll!!
        }
        _PresentToAll = ImageVector.Builder(
            name = "PresentToAll",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 3f)
                horizontalLineTo(1f)
                verticalLineToRelative(18f)
                horizontalLineToRelative(22f)
                verticalLineTo(3f)
                close()
                moveToRelative(-2f, 16.02f)
                horizontalLineTo(3f)
                verticalLineTo(4.98f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(14.04f)
                close()
                moveTo(10f, 12f)
                horizontalLineTo(8f)
                lineToRelative(4f, -4f)
                lineToRelative(4f, 4f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-4f)
                close()
            }
        }.build()
        return _PresentToAll!!
    }

@Suppress("ObjectPropertyName")
private var _PresentToAll: ImageVector? = null
