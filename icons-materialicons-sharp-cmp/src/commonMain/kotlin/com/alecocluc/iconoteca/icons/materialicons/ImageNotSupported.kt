package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.ImageNotSupported: ImageVector
    get() {
        if (_ImageNotSupported != null) {
            return _ImageNotSupported!!
        }
        _ImageNotSupported = ImageVector.Builder(
            name = "ImageNotSupported",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21.9f, 21.9f)
                lineToRelative(-8.49f, -8.49f)
                lineTo(3f, 3f)
                lineToRelative(-0.9f, -0.9f)
                lineTo(0.69f, 3.51f)
                lineTo(3f, 5.83f)
                verticalLineTo(21f)
                horizontalLineToRelative(15.17f)
                lineToRelative(2.31f, 2.31f)
                lineToRelative(1.42f, -1.41f)
                close()
                moveTo(5f, 18f)
                lineToRelative(3.5f, -4.5f)
                lineToRelative(2.5f, 3.01f)
                lineTo(12.17f, 15f)
                lineToRelative(3f, 3f)
                horizontalLineTo(5f)
                close()
                moveToRelative(16f, 0.17f)
                lineTo(5.83f, 3f)
                horizontalLineTo(21f)
                verticalLineToRelative(15.17f)
                close()
            }
        }.build()
        return _ImageNotSupported!!
    }

@Suppress("ObjectPropertyName")
private var _ImageNotSupported: ImageVector? = null
