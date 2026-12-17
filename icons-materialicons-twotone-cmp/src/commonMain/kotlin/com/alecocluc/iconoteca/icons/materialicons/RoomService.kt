package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.RoomService: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 9.58f)
                curveToRelative(-2.95f, 0f, -5.47f, 1.83f, -6.5f, 4.41f)
                horizontalLineToRelative(13f)
                arcTo(7.002f, 7.002f, 0f, false, false, 12f, 9.58f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 17f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(2f)
                horizontalLineTo(2f)
                close()
                moveToRelative(11.84f, -9.21f)
                arcTo(2.006f, 2.006f, 0f, false, false, 12f, 5f)
                arcToRelative(2.006f, 2.006f, 0f, false, false, -1.84f, 2.79f)
                curveTo(6.25f, 8.6f, 3.27f, 11.93f, 3f, 16f)
                horizontalLineToRelative(18f)
                curveToRelative(-0.27f, -4.07f, -3.25f, -7.4f, -7.16f, -8.21f)
                close()
                moveTo(12f, 9.58f)
                curveToRelative(2.95f, 0f, 5.47f, 1.83f, 6.5f, 4.41f)
                horizontalLineToRelative(-13f)
                arcTo(7.002f, 7.002f, 0f, false, true, 12f, 9.58f)
                close()
            }
        }.build()
        return _RoomService!!
    }

@Suppress("ObjectPropertyName")
private var _RoomService: ImageVector? = null
