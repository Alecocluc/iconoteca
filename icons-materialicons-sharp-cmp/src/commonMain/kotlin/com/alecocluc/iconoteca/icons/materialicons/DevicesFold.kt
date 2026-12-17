package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.DevicesFold: ImageVector
    get() {
        if (_DevicesFold != null) {
            return _DevicesFold!!
        }
        _DevicesFold = ImageVector.Builder(
            name = "DevicesFold",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 3f)
                verticalLineTo(-0.03f)
                lineToRelative(-7f, 3f)
                verticalLineTo(21f)
                horizontalLineToRelative(12f)
                verticalLineTo(3f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(3f, 16f)
                horizontalLineToRelative(-5.33f)
                lineTo(17f, 18f)
                verticalLineTo(5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(14f)
                close()
                moveTo(2f, 3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineTo(2f)
                close()
                moveToRelative(0f, 16f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineTo(2f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineTo(2f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineTo(2f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineTo(2f)
                close()
                moveToRelative(4f, -4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(0f, 16f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineTo(6f)
                close()
            }
        }.build()
        return _DevicesFold!!
    }

@Suppress("ObjectPropertyName")
private var _DevicesFold: ImageVector? = null
