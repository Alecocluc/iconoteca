package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.SystemSecurityUpdate: ImageVector
    get() {
        if (_SystemSecurityUpdate != null) {
            return _SystemSecurityUpdate!!
        }
        _SystemSecurityUpdate = ImageVector.Builder(
            name = "SystemSecurityUpdate",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 1f)
                verticalLineToRelative(22f)
                horizontalLineToRelative(14f)
                verticalLineTo(1f)
                horizontalLineTo(5f)
                close()
                moveToRelative(12f, 17f)
                horizontalLineTo(7f)
                verticalLineTo(6f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(-1f, -6f)
                horizontalLineToRelative(-3f)
                verticalLineTo(8f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(4f)
                horizontalLineTo(8f)
                lineToRelative(4f, 4f)
                lineToRelative(4f, -4f)
                close()
            }
        }.build()
        return _SystemSecurityUpdate!!
    }

@Suppress("ObjectPropertyName")
private var _SystemSecurityUpdate: ImageVector? = null
