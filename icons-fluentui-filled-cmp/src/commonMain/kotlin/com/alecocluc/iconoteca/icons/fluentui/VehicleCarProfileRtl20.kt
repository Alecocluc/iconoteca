package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VehicleCarProfileRtl20: ImageVector
    get() {
        if (_VehicleCarProfileRtl20 != null) {
            return _VehicleCarProfileRtl20!!
        }
        _VehicleCarProfileRtl20 = ImageVector.Builder(
            name = "VehicleCarProfileRtl20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.02f, 13.84f)
                arcTo(1.75f, 1.75f, 0f, false, true, 2f, 12.25f)
                verticalLineToRelative(-1.21f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.86f, -2.42f)
                lineToRelative(2.09f, -0.56f)
                lineTo(7.49f, 5.3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9.68f, 4f)
                horizontalLineToRelative(3.38f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.37f, 1.7f)
                lineToRelative(0.82f, 2.48f)
                arcTo(2.5f, 2.5f, 0f, false, true, 18f, 10.56f)
                verticalLineToRelative(1.69f)
                curveToRelative(0f, 0.7f, -0.42f, 1.32f, -1.02f, 1.6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -4.93f, 0.15f)
                horizontalLineToRelative(-4.1f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -4.93f, -0.16f)
                close()
                moveTo(13.06f, 5f)
                horizontalLineTo(12f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3.14f)
                lineToRelative(-0.66f, -1.97f)
                arcTo(1.5f, 1.5f, 0f, false, false, 13.06f, 5f)
                close()
                moveToRelative(-4.7f, 0.77f)
                lineTo(7.14f, 8f)
                horizontalLineTo(11f)
                verticalLineTo(5f)
                horizontalLineTo(9.68f)
                curveToRelative(-0.55f, 0f, -1.05f, 0.3f, -1.31f, 0.77f)
                close()
                moveTo(16f, 13.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                close()
                moveToRelative(-9f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                close()
            }
        }.build()
        return _VehicleCarProfileRtl20!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleCarProfileRtl20: ImageVector? = null
