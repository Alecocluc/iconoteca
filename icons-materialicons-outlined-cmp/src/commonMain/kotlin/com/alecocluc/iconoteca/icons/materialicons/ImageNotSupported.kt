package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.ImageNotSupported: ImageVector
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
                lineToRelative(-6.1f, -6.1f)
                lineToRelative(-2.69f, -2.69f)
                lineTo(5f, 5f)
                lineTo(3.59f, 3.59f)
                lineTo(2.1f, 2.1f)
                lineTo(0.69f, 3.51f)
                lineTo(3f, 5.83f)
                verticalLineTo(19f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(13.17f)
                lineToRelative(2.31f, 2.31f)
                lineToRelative(1.42f, -1.41f)
                close()
                moveTo(5f, 19f)
                verticalLineTo(7.83f)
                lineToRelative(6.84f, 6.84f)
                lineToRelative(-0.84f, 1.05f)
                lineTo(9f, 13f)
                lineToRelative(-3f, 4f)
                horizontalLineToRelative(8.17f)
                lineToRelative(2f, 2f)
                horizontalLineTo(5f)
                close()
                moveTo(7.83f, 5f)
                lineToRelative(-2f, -2f)
                horizontalLineTo(19f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                verticalLineToRelative(13.17f)
                lineToRelative(-2f, -2f)
                verticalLineTo(5f)
                horizontalLineTo(7.83f)
                close()
            }
        }.build()
        return _ImageNotSupported!!
    }

@Suppress("ObjectPropertyName")
private var _ImageNotSupported: ImageVector? = null
