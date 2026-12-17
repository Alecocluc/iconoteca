package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VehicleCableCar24: ImageVector
    get() {
        if (_VehicleCableCar24 != null) {
            return _VehicleCableCar24!!
        }
        _VehicleCableCar24 = ImageVector.Builder(
            name = "VehicleCableCar24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.15f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0.2f, 1.5f)
                lineToRelative(-6.85f, 0.92f)
                verticalLineToRelative(1.83f)
                curveToRelative(0f, 0.64f, -0.19f, 1.24f, -0.51f, 1.75f)
                horizontalLineToRelative(2.76f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(3.25f)
                horizontalLineTo(4f)
                verticalLineToRelative(-3.25f)
                curveTo(4f, 10.45f, 5.46f, 9f, 7.25f, 9f)
                horizontalLineToRelative(4f)
                curveTo(12.22f, 9f, 13f, 8.22f, 13f, 7.25f)
                verticalLineTo(5.62f)
                lineTo(2.85f, 7f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -0.2f, -1.48f)
                lineTo(13f, 4.1f)
                verticalLineToRelative(-0.36f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(0.16f)
                lineToRelative(6.65f, -0.9f)
                close()
                moveTo(20f, 17f)
                verticalLineToRelative(1.75f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 21f, 4f, 20f, 4f, 18.75f)
                verticalLineTo(17f)
                horizontalLineToRelative(16f)
                close()
            }
        }.build()
        return _VehicleCableCar24!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleCableCar24: ImageVector? = null
