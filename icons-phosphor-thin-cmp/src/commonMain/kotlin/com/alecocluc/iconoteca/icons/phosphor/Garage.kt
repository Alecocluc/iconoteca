package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Garage: ImageVector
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
                moveTo(240f, 196f)
                horizontalLineTo(228f)
                verticalLineTo(98.67f)
                arcToRelative(12f, 12f, 0f, false, false, -5.34f, -10f)
                lineTo(134.66f, 30f)
                arcToRelative(12f, 12f, 0f, false, false, -13.32f, 0f)
                lineToRelative(-88f, 58.67f)
                arcToRelative(12f, 12f, 0f, false, false, -5.34f, 10f)
                verticalLineTo(196f)
                horizontalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(240f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(36f, 98.67f)
                arcToRelative(4f, 4f, 0f, false, true, 1.78f, -3.33f)
                lineToRelative(88f, -58.66f)
                arcToRelative(4f, 4f, 0f, false, true, 4.44f, 0f)
                lineToRelative(88f, 58.66f)
                arcTo(4f, 4f, 0f, false, true, 220f, 98.67f)
                verticalLineTo(196f)
                horizontalLineTo(188f)
                verticalLineTo(136f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(60f)
                horizontalLineTo(36f)
                close()
                moveTo(180f, 140f)
                verticalLineToRelative(24f)
                horizontalLineTo(132f)
                verticalLineTo(140f)
                close()
                moveToRelative(-56f, 24f)
                horizontalLineTo(76f)
                verticalLineTo(140f)
                horizontalLineToRelative(48f)
                close()
                moveToRelative(-48f, 8f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(24f)
                horizontalLineTo(76f)
                close()
                moveToRelative(56f, 0f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(24f)
                horizontalLineTo(132f)
                close()
            }
        }.build()
        return _Garage!!
    }

@Suppress("ObjectPropertyName")
private var _Garage: ImageVector? = null
