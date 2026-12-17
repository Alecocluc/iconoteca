package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VehicleTruckCheckmark20: ImageVector
    get() {
        if (_VehicleTruckCheckmark20 != null) {
            return _VehicleTruckCheckmark20!!
        }
        _VehicleTruckCheckmark20 = ImageVector.Builder(
            name = "VehicleTruckCheckmark20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 5.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveTo(4.85f, 7.35f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineTo(4.5f, 6.29f)
                lineToRelative(-0.65f, -0.64f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1f, 1f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                close()
                moveTo(12.25f, 4f)
                horizontalLineTo(10.8f)
                curveToRelative(-0.1f, -0.35f, -0.23f, -0.68f, -0.39f, -1f)
                horizontalLineToRelative(1.85f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(6f)
                horizontalLineToRelative(0.88f)
                curveToRelative(0.57f, 0f, 1.1f, 0.32f, 1.34f, 0.83f)
                lineToRelative(1.62f, 3.24f)
                curveToRelative(0.1f, 0.2f, 0.16f, 0.43f, 0.16f, 0.67f)
                verticalLineToRelative(3.76f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-1.55f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -4.9f, 0f)
                horizontalLineToRelative(-1.1f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -4.9f, 0f)
                horizontalLineTo(3.8f)
                curveToRelative(-0.96f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(9.78f)
                curveToRelative(0.31f, 0.25f, 0.65f, 0.46f, 1f, 0.64f)
                verticalLineToRelative(3.83f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(0.26f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 4.9f, 0f)
                horizontalLineToRelative(1.1f)
                arcTo(2.5f, 2.5f, 0f, false, true, 13f, 13.05f)
                verticalLineToRelative(-8.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
                moveTo(14f, 13.5f)
                curveToRelative(0.48f, 0.36f, 0.83f, 0.89f, 0.95f, 1.5f)
                horizontalLineToRelative(1.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(2.5f)
                close()
                moveToRelative(0f, -3.5f)
                horizontalLineToRelative(2.7f)
                lineToRelative(-1.37f, -2.72f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.45f, -0.28f)
                horizontalLineTo(14f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(-7.5f, 4f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveToRelative(4.5f, 1.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                close()
            }
        }.build()
        return _VehicleTruckCheckmark20!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleTruckCheckmark20: ImageVector? = null
