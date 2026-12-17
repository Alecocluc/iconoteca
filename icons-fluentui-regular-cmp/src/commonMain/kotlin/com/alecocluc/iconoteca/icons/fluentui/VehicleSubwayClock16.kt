package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VehicleSubwayClock16: ImageVector
    get() {
        if (_VehicleSubwayClock16 != null) {
            return _VehicleSubwayClock16!!
        }
        _VehicleSubwayClock16 = ImageVector.Builder(
            name = "VehicleSubwayClock16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 4.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveTo(4.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(5f)
                verticalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveToRelative(2.35f, 7.47f)
                curveToRelative(-0.57f, 0.27f, -1.2f, 0.45f, -1.85f, 0.5f)
                verticalLineTo(10f)
                arcToRelative(1f, 1f, 0f, true, false, 1.85f, -0.53f)
                close()
                moveTo(9.4f, 7f)
                curveToRelative(-0.18f, 0.36f, -0.4f, 0.7f, -0.66f, 1f)
                horizontalLineTo(13f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-7f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 10.5f)
                verticalLineToRelative(-0.7f)
                curveToRelative(-0.35f, -0.1f, -0.68f, -0.24f, -1f, -0.4f)
                verticalLineToRelative(1.1f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 13f)
                horizontalLineToRelative(0.62f)
                lineToRelative(-1.87f, 1.07f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.5f, 0.86f)
                lineTo(7.13f, 13f)
                horizontalLineToRelative(1.74f)
                lineToRelative(3.38f, 1.93f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.5f, -0.86f)
                lineTo(10.88f, 13f)
                horizontalLineToRelative(0.62f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-6f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineTo(9.4f)
                curveToRelative(0.16f, 0.32f, 0.3f, 0.65f, 0.4f, 1f)
                horizontalLineToRelative(1.7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(7f)
                horizontalLineTo(9.4f)
                close()
                moveToRelative(0.6f, 4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _VehicleSubwayClock16!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleSubwayClock16: ImageVector? = null
