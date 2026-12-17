package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.AirlineSeatFlat: ImageVector
    get() {
        if (_AirlineSeatFlat != null) {
            return _AirlineSeatFlat!!
        }
        _AirlineSeatFlat = ImageVector.Builder(
            name = "AirlineSeatFlat",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 11f)
                verticalLineToRelative(2f)
                horizontalLineTo(9f)
                verticalLineTo(7f)
                horizontalLineToRelative(9f)
                curveToRelative(2.21f, 0f, 4f, 1.79f, 4f, 4f)
                close()
                moveTo(2f, 14f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-2f)
                horizontalLineTo(2f)
                close()
                moveToRelative(5.14f, -1.9f)
                arcToRelative(3f, 3f, 0f, false, false, -0.04f, -4.24f)
                arcToRelative(3f, 3f, 0f, false, false, -4.24f, 0.04f)
                arcToRelative(3f, 3f, 0f, false, false, 0.04f, 4.24f)
                arcToRelative(3f, 3f, 0f, false, false, 4.24f, -0.04f)
                close()
            }
        }.build()
        return _AirlineSeatFlat!!
    }

@Suppress("ObjectPropertyName")
private var _AirlineSeatFlat: ImageVector? = null
