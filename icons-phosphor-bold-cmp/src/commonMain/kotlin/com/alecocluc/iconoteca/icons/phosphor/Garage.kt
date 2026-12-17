package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Garage: ImageVector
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
                moveTo(240f, 188f)
                horizontalLineToRelative(-4f)
                verticalLineTo(98.67f)
                arcTo(20f, 20f, 0f, false, false, 227.09f, 82f)
                lineToRelative(-88f, -58.66f)
                arcToRelative(19.94f, 19.94f, 0f, false, false, -22.18f, 0f)
                lineTo(28.91f, 82f)
                arcTo(20f, 20f, 0f, false, false, 20f, 98.67f)
                verticalLineTo(188f)
                horizontalLineTo(16f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(240f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(44f, 100.81f)
                lineToRelative(84f, -56f)
                lineToRelative(84f, 56f)
                verticalLineTo(188f)
                horizontalLineTo(196f)
                verticalLineTo(120f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(68f)
                horizontalLineTo(44f)
                close()
                moveTo(172f, 132f)
                verticalLineToRelative(16f)
                horizontalLineTo(140f)
                verticalLineTo(132f)
                close()
                moveToRelative(-56f, 16f)
                horizontalLineTo(84f)
                verticalLineTo(132f)
                horizontalLineToRelative(32f)
                close()
                moveTo(84f, 172f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(16f)
                horizontalLineTo(84f)
                close()
                moveToRelative(56f, 0f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(16f)
                horizontalLineTo(140f)
                close()
            }
        }.build()
        return _Garage!!
    }

@Suppress("ObjectPropertyName")
private var _Garage: ImageVector? = null
