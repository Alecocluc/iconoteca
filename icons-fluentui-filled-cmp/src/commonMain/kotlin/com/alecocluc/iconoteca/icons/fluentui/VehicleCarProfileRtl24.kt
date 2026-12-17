package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VehicleCarProfileRtl24: ImageVector
    get() {
        if (_VehicleCarProfileRtl24 != null) {
            return _VehicleCarProfileRtl24!!
        }
        _VehicleCarProfileRtl24 = ImageVector.Builder(
            name = "VehicleCarProfileRtl24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.97f, 4f)
                curveToRelative(1.24f, 0f, 2.33f, 0.83f, 2.66f, 2.03f)
                lineToRelative(0.95f, 3.49f)
                arcTo(2.75f, 2.75f, 0f, false, true, 22f, 12.25f)
                verticalLineToRelative(2.25f)
                curveToRelative(0f, 0.86f, -0.4f, 1.64f, -1.02f, 2.14f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -6.32f, 0.61f)
                horizontalLineTo(9.84f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -6.25f, -0.26f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 14.5f)
                verticalLineToRelative(-1.69f)
                curveToRelative(0f, -1.26f, 0.86f, -2.36f, 2.08f, -2.67f)
                lineToRelative(2.19f, -0.54f)
                lineToRelative(2.5f, -4.25f)
                curveToRelative(0.5f, -0.84f, 1.4f, -1.35f, 2.37f, -1.35f)
                horizontalLineToRelative(4.83f)
                close()
                moveToRelative(1.2f, 2.42f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.2f, -0.92f)
                horizontalLineTo(14.5f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(3.52f)
                lineToRelative(-0.84f, -3.08f)
                close()
                moveTo(13f, 9.5f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-1.86f)
                curveToRelative(-0.44f, 0f, -0.85f, 0.23f, -1.07f, 0.61f)
                lineToRelative(-2f, 3.39f)
                horizontalLineTo(13f)
                close()
                moveToRelative(4.75f, 5f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 0f, 3.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, -3.5f)
                close()
                moveTo(8.5f, 16.25f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, -3.5f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 3.5f, 0f)
                close()
            }
        }.build()
        return _VehicleCarProfileRtl24!!
    }

@Suppress("ObjectPropertyName")
private var _VehicleCarProfileRtl24: ImageVector? = null
