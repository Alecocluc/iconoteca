package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VehicleCarProfileRtl16: ImageVector
    get() {
        if (_VehicleCarProfileRtl16 != null) {
            return _VehicleCarProfileRtl16!!
        }
        _VehicleCarProfileRtl16 = ImageVector.Builder(
            name = "VehicleCarProfileRtl16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(4.22f, 6.5f)
                lineToRelative(0.14f, -0.05f)
                lineToRelative(1.13f, -2.13f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7.7f, 3f)
                horizontalLineToRelative(2.86f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.37f, 1.7f)
                lineToRelative(0.54f, 1.63f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 8.63f)
                verticalLineToRelative(1.12f)
                curveToRelative(0f, 0.71f, -0.42f, 1.32f, -1.03f, 1.6f)
                arcToRelative(2f, 2f, 0f, false, true, -3.9f, 0.15f)
                horizontalLineTo(5.93f)
                arcToRelative(2f, 2f, 0f, false, true, -3.91f, -0.15f)
                arcTo(1.75f, 1.75f, 0f, false, true, 1f, 9.75f)
                verticalLineToRelative(-0.34f)
                curveToRelative(0f, -1.06f, 0.67f, -2f, 1.66f, -2.35f)
                lineToRelative(1.51f, -0.54f)
                verticalLineTo(6.5f)
                horizontalLineToRelative(0.05f)
                close()
                moveToRelative(7.76f, -1.47f)
                arcTo(1.5f, 1.5f, 0f, false, false, 10.56f, 4f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(2.97f)
                lineToRelative(-0.49f, -1.47f)
                close()
                moveTo(5.47f, 6.5f)
                horizontalLineTo(8.5f)
                verticalLineTo(4f)
                horizontalLineToRelative(-0.8f)
                curveToRelative(-0.55f, 0f, -1.06f, 0.3f, -1.32f, 0.8f)
                lineToRelative(-0.91f, 1.7f)
                close()
                moveTo(13f, 11f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
                moveToRelative(-9f, -1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
            }
        }.build()
        return _VehicleCarProfileRtl16!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleCarProfileRtl16: ImageVector? = null
