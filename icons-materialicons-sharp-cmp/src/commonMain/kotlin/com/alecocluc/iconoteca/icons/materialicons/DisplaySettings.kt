package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.DisplaySettings: ImageVector
    get() {
        if (_DisplaySettings != null) {
            return _DisplaySettings!!
        }
        _DisplaySettings = ImageVector.Builder(
            name = "DisplaySettings",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 3f)
                horizontalLineTo(2f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(6f)
                verticalLineTo(3f)
                close()
                moveToRelative(-2f, 14f)
                horizontalLineTo(4f)
                verticalLineTo(5f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(12f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 8.25f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(6f)
                close()
                moveToRelative(10.5f, 1.5f)
                horizontalLineTo(18f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(-1.5f)
                verticalLineTo(7f)
                horizontalLineTo(15f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(1.5f)
                close()
                moveToRelative(-6.5f, 2.5f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(-8f)
                close()
                moveTo(7.5f, 15f)
                horizontalLineTo(9f)
                verticalLineToRelative(-4f)
                horizontalLineTo(7.5f)
                verticalLineToRelative(1.25f)
                horizontalLineTo(6f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(1.5f)
                close()
            }
        }.build()
        return _DisplaySettings!!
    }

@Suppress("ObjectPropertyName")
private var _DisplaySettings: ImageVector? = null
