package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Garage: ImageVector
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
                moveTo(240f, 194f)
                horizontalLineTo(230f)
                verticalLineTo(98.67f)
                arcTo(14f, 14f, 0f, false, false, 223.77f, 87f)
                lineToRelative(-88f, -58.66f)
                arcToRelative(14f, 14f, 0f, false, false, -15.54f, 0f)
                lineTo(32.23f, 87f)
                arcTo(14f, 14f, 0f, false, false, 26f, 98.67f)
                verticalLineTo(194f)
                horizontalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(240f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(38f, 98.67f)
                arcTo(2f, 2f, 0f, false, true, 38.89f, 97f)
                lineToRelative(88f, -58.67f)
                arcToRelative(2f, 2f, 0f, false, true, 2.22f, 0f)
                lineToRelative(88f, 58.67f)
                arcToRelative(2f, 2f, 0f, false, true, 0.89f, 1.66f)
                verticalLineTo(194f)
                horizontalLineTo(190f)
                verticalLineTo(136f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(58f)
                horizontalLineTo(38f)
                close()
                moveTo(178f, 142f)
                verticalLineToRelative(20f)
                horizontalLineTo(134f)
                verticalLineTo(142f)
                close()
                moveToRelative(-56f, 20f)
                horizontalLineTo(78f)
                verticalLineTo(142f)
                horizontalLineToRelative(44f)
                close()
                moveTo(78f, 174f)
                horizontalLineToRelative(44f)
                verticalLineToRelative(20f)
                horizontalLineTo(78f)
                close()
                moveToRelative(56f, 0f)
                horizontalLineToRelative(44f)
                verticalLineToRelative(20f)
                horizontalLineTo(134f)
                close()
            }
        }.build()
        return _Garage!!
    }

@Suppress("ObjectPropertyName")
private var _Garage: ImageVector? = null
