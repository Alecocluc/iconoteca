package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VehicleSubwayClock16: ImageVector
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
                moveToRelative(0f, 8f)
                curveToRelative(0.17f, 0f, 0.34f, 0f, 0.5f, -0.02f)
                verticalLineTo(10f)
                arcToRelative(1f, 1f, 0f, true, false, 1.85f, -0.53f)
                arcTo(5.52f, 5.52f, 0f, false, false, 8.75f, 8f)
                horizontalLineTo(13f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(9.8f)
                curveToRelative(-0.1f, -0.35f, -0.24f, -0.68f, -0.4f, -1f)
                horizontalLineToRelative(2.1f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-0.62f)
                lineToRelative(1.87f, 1.07f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.5f, 0.86f)
                lineTo(8.87f, 13f)
                horizontalLineTo(7.13f)
                lineToRelative(-3.38f, 1.93f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.86f)
                lineTo(5.12f, 13f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 10.5f)
                verticalLineTo(9.4f)
                curveToRelative(0.75f, 0.38f, 1.6f, 0.6f, 2.5f, 0.6f)
                close()
                moveToRelative(5.5f, 1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _VehicleSubwayClock16!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleSubwayClock16: ImageVector? = null
