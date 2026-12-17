package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VehicleRv16: ImageVector
    get() {
        if (_VehicleRv16 != null) {
            return _VehicleRv16!!
        }
        _VehicleRv16 = ImageVector.Builder(
            name = "VehicleRv16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.62f, 2f)
                curveToRelative(0.88f, 0.1f, 1.57f, 0.84f, 1.57f, 1.75f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-0.38f)
                lineToRelative(1.06f, 2.11f)
                curveTo(14.53f, 8.36f, 15f, 9f, 15f, 9.75f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(13f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                horizontalLineTo(7f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                horizontalLineToRelative(-0.25f)
                curveTo(1.78f, 12f, 1f, 11.22f, 1f, 10.25f)
                verticalLineToRelative(-6.5f)
                curveTo(1f, 2.78f, 1.78f, 2f, 2.75f, 2f)
                horizontalLineToRelative(9.87f)
                close()
                moveTo(5f, 11f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveToRelative(6f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveTo(9.75f, 6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(8f)
                horizontalLineToRelative(3.7f)
                lineToRelative(-1f, -2f)
                horizontalLineTo(9.74f)
                close()
                moveTo(4f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -0.9f, -1f)
                horizontalLineTo(4f)
                close()
            }
        }.build()
        return _VehicleRv16!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleRv16: ImageVector? = null
