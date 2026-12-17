package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VehicleTruckProfile32: ImageVector
    get() {
        if (_VehicleTruckProfile32 != null) {
            return _VehicleTruckProfile32!!
        }
        _VehicleTruckProfile32 = ImageVector.Builder(
            name = "VehicleTruckProfile32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 6.25f)
                verticalLineToRelative(16.5f)
                curveTo(2f, 24.55f, 3.46f, 26f, 5.25f, 26f)
                horizontalLineToRelative(0.88f)
                arcToRelative(4f, 4f, 0f, false, false, 7.74f, 0f)
                horizontalLineToRelative(2.26f)
                arcToRelative(4f, 4f, 0f, false, false, 7.74f, 0f)
                horizontalLineToRelative(2.88f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-7.29f)
                curveToRelative(0f, -0.44f, -0.09f, -0.87f, -0.26f, -1.28f)
                lineTo(27.5f, 8.97f)
                arcTo(3.25f, 3.25f, 0f, false, false, 24.52f, 7f)
                horizontalLineTo(22f)
                verticalLineToRelative(-0.75f)
                curveTo(22f, 4.45f, 20.54f, 3f, 18.75f, 3f)
                horizontalLineTo(5.25f)
                close()
                moveToRelative(18.62f, 21f)
                arcTo(4f, 4f, 0f, false, false, 22f, 21.54f)
                verticalLineTo(16f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(0.75f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-2.88f)
                close()
                moveTo(20f, 21f)
                arcToRelative(4f, 4f, 0f, false, false, -3.87f, 3f)
                horizontalLineToRelative(-2.26f)
                arcToRelative(4f, 4f, 0f, false, false, -7.74f, 0f)
                horizontalLineToRelative(-0.88f)
                curveTo(4.56f, 24f, 4f, 23.44f, 4f, 22.75f)
                verticalLineTo(6.25f)
                curveTo(4f, 5.56f, 4.56f, 5f, 5.25f, 5f)
                horizontalLineToRelative(13.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineTo(21f)
                close()
                moveToRelative(-1.73f, 3f)
                arcToRelative(2f, 2f, 0f, true, true, 3.46f, 2f)
                arcToRelative(2f, 2f, 0f, false, true, -3.46f, -2f)
                close()
                moveTo(10f, 27f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 4f)
                close()
                moveToRelative(12f, -13f)
                verticalLineTo(9f)
                horizontalLineToRelative(2.52f)
                curveToRelative(0.5f, 0f, 0.95f, 0.3f, 1.15f, 0.76f)
                lineTo(27.48f, 14f)
                horizontalLineTo(22f)
                close()
            }
        }.build()
        return _VehicleTruckProfile32!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleTruckProfile32: ImageVector? = null
