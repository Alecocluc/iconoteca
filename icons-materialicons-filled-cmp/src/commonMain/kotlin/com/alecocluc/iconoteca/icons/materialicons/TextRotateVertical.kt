package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.TextRotateVertical: ImageVector
    get() {
        if (_TextRotateVertical != null) {
            return _TextRotateVertical!!
        }
        _TextRotateVertical = ImageVector.Builder(
            name = "TextRotateVertical",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.75f, 5f)
                horizontalLineToRelative(-1.5f)
                lineTo(9.5f, 16f)
                horizontalLineToRelative(2.1f)
                lineToRelative(0.9f, -2.2f)
                horizontalLineToRelative(5f)
                lineToRelative(0.9f, 2.2f)
                horizontalLineToRelative(2.1f)
                lineTo(15.75f, 5f)
                close()
                moveToRelative(-2.62f, 7f)
                lineTo(15f, 6.98f)
                lineTo(16.87f, 12f)
                horizontalLineToRelative(-3.74f)
                close()
                moveTo(6f, 19.75f)
                lineToRelative(3f, -3f)
                horizontalLineTo(7f)
                verticalLineTo(4.25f)
                horizontalLineTo(5f)
                verticalLineToRelative(12.5f)
                horizontalLineTo(3f)
                lineToRelative(3f, 3f)
                close()
            }
        }.build()
        return _TextRotateVertical!!
    }

@Suppress("ObjectPropertyName")
private var _TextRotateVertical: ImageVector? = null
