package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.RoomService: ImageVector
    get() {
        if (_RoomService != null) {
            return _RoomService!!
        }
        _RoomService = ImageVector.Builder(
            name = "RoomService",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 17f)
                horizontalLineToRelative(18f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                horizontalLineTo(3f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                close()
                moveToRelative(10.84f, -9.21f)
                arcTo(2.006f, 2.006f, 0f, false, false, 12f, 5f)
                arcToRelative(2.006f, 2.006f, 0f, false, false, -1.84f, 2.79f)
                curveTo(6.25f, 8.6f, 3.27f, 11.93f, 3f, 16f)
                horizontalLineToRelative(18f)
                curveToRelative(-0.27f, -4.07f, -3.25f, -7.4f, -7.16f, -8.21f)
                close()
            }
        }.build()
        return _RoomService!!
    }

@Suppress("ObjectPropertyName")
private var _RoomService: ImageVector? = null
