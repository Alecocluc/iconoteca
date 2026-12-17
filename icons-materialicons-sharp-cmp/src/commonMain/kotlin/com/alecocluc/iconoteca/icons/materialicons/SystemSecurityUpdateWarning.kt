package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.SystemSecurityUpdateWarning: ImageVector
    get() {
        if (_SystemSecurityUpdateWarning != null) {
            return _SystemSecurityUpdateWarning!!
        }
        _SystemSecurityUpdateWarning = ImageVector.Builder(
            name = "SystemSecurityUpdateWarning",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 15f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(0f, -8f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.01f, 1f)
                verticalLineToRelative(22f)
                horizontalLineTo(19f)
                verticalLineTo(1f)
                horizontalLineTo(5.01f)
                close()
                moveTo(17f, 18f)
                horizontalLineTo(7f)
                verticalLineTo(6f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(12f)
                close()
            }
        }.build()
        return _SystemSecurityUpdateWarning!!
    }

@Suppress("ObjectPropertyName")
private var _SystemSecurityUpdateWarning: ImageVector? = null
