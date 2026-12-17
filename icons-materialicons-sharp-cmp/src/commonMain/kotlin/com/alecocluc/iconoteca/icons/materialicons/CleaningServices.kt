package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.CleaningServices: ImageVector
    get() {
        if (_CleaningServices != null) {
            return _CleaningServices!!
        }
        _CleaningServices = ImageVector.Builder(
            name = "CleaningServices",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 11f)
                verticalLineTo(1f)
                horizontalLineTo(9f)
                verticalLineToRelative(10f)
                horizontalLineTo(3f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(18f)
                verticalLineTo(11f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(4f, 10f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(4f)
                horizontalLineTo(9f)
                verticalLineToRelative(-4f)
                horizontalLineTo(7f)
                verticalLineToRelative(4f)
                horizontalLineTo(5f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(8f)
                close()
            }
        }.build()
        return _CleaningServices!!
    }

@Suppress("ObjectPropertyName")
private var _CleaningServices: ImageVector? = null
