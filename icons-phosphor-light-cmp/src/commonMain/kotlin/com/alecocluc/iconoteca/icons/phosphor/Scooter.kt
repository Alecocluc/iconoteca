package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Scooter: ImageVector
    get() {
        if (_Scooter != null) {
            return _Scooter!!
        }
        _Scooter = ImageVector.Builder(
            name = "Scooter",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212f, 138f)
                arcToRelative(34.32f, 34.32f, 0f, false, false, -4.89f, 0.36f)
                lineToRelative(-11.27f, -33.82f)
                verticalLineToRelative(0f)
                lineTo(173.69f, 38.1f)
                arcTo(6f, 6f, 0f, false, false, 168f, 34f)
                horizontalLineTo(136f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(27.68f)
                lineToRelative(19.75f, 59.25f)
                lineTo(133.07f, 170f)
                horizontalLineTo(77.94f)
                arcToRelative(34f, 34f, 0f, true, false, -1.44f, 12f)
                horizontalLineTo(136f)
                arcToRelative(6f, 6f, 0f, false, false, 4.74f, -2.32f)
                lineTo(188f, 118.93f)
                lineToRelative(7.74f, 23.23f)
                arcTo(34f, 34f, 0f, true, false, 212f, 138f)
                close()
                moveTo(44f, 194f)
                arcToRelative(22f, 22f, 0f, true, true, 22f, -22f)
                arcTo(22f, 22f, 0f, false, true, 44f, 194f)
                close()
                moveToRelative(168f, 0f)
                arcToRelative(22f, 22f, 0f, true, true, 22f, -22f)
                arcTo(22f, 22f, 0f, false, true, 212f, 194f)
                close()
            }
        }.build()
        return _Scooter!!
    }

@Suppress("ObjectPropertyName")
private var _Scooter: ImageVector? = null
