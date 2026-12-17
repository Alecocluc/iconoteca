package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.HomeRepairService: ImageVector
    get() {
        if (_HomeRepairService != null) {
            return _HomeRepairService!!
        }
        _HomeRepairService = ImageVector.Builder(
            name = "HomeRepairService",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 16f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-1f)
                horizontalLineTo(8f)
                verticalLineToRelative(1f)
                horizontalLineTo(6f)
                verticalLineToRelative(-1f)
                horizontalLineTo(2f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(-1f, -8f)
                verticalLineTo(4f)
                horizontalLineTo(7f)
                verticalLineToRelative(4f)
                horizontalLineTo(2f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(4f)
                verticalLineTo(8f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(9f, 6f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                horizontalLineTo(9f)
                verticalLineTo(6f)
                close()
            }
        }.build()
        return _HomeRepairService!!
    }

@Suppress("ObjectPropertyName")
private var _HomeRepairService: ImageVector? = null
