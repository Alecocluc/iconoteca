package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VehicleSubwayClock20: ImageVector
    get() {
        if (_VehicleSubwayClock20 != null) {
            return _VehicleSubwayClock20!!
        }
        _VehicleSubwayClock20 = ImageVector.Builder(
            name = "VehicleSubwayClock20",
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
                moveTo(5.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveTo(4f, 11f)
                verticalLineToRelative(-0.2f)
                curveToRelative(-0.35f, -0.1f, -0.68f, -0.24f, -1f, -0.4f)
                verticalLineTo(14f)
                arcToRelative(3f, 3f, 0f, false, false, 2.68f, 2.98f)
                lineTo(3.3f, 18.04f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.4f, 0.92f)
                lineTo(8.1f, 17f)
                horizontalLineToRelative(3.8f)
                lineToRelative(4.4f, 1.96f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.4f, -0.92f)
                lineToRelative(-2.38f, -1.06f)
                arcTo(3f, 3f, 0f, false, false, 17f, 14f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineToRelative(-3.6f)
                curveToRelative(0.16f, 0.32f, 0.3f, 0.65f, 0.4f, 1f)
                horizontalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(5f)
                horizontalLineTo(4f)
                close()
                moveToRelative(4f, 3f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(5f, 1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(-0.99f, 1f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-1.99f)
                close()
            }
        }.build()
        return _VehicleSubwayClock20!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleSubwayClock20: ImageVector? = null
