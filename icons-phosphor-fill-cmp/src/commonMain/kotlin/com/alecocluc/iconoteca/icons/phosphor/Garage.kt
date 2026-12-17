package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Garage: ImageVector
    get() {
        if (_Garage != null) {
            return _Garage!!
        }
        _Garage = ImageVector.Builder(
            name = "Garage",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 192f)
                horizontalLineToRelative(-8f)
                verticalLineTo(98.67f)
                arcToRelative(16f, 16f, 0f, false, false, -7.12f, -13.31f)
                lineToRelative(-88f, -58.67f)
                arcToRelative(16f, 16f, 0f, false, false, -17.75f, 0f)
                lineToRelative(-88f, 58.67f)
                arcTo(16f, 16f, 0f, false, false, 24f, 98.67f)
                verticalLineTo(192f)
                horizontalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(240f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(136f, 128f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(24f)
                horizontalLineTo(136f)
                close()
                moveToRelative(-16f, 24f)
                horizontalLineTo(64f)
                verticalLineTo(128f)
                horizontalLineToRelative(56f)
                close()
                moveTo(64f, 168f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(24f)
                horizontalLineTo(64f)
                close()
                moveToRelative(72f, 0f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(24f)
                horizontalLineTo(136f)
                close()
            }
        }.build()
        return _Garage!!
    }

@Suppress("ObjectPropertyName")
private var _Garage: ImageVector? = null
