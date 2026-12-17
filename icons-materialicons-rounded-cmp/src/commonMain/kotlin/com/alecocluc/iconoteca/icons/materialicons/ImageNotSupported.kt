package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.ImageNotSupported: ImageVector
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
                moveToRelative(21.19f, 21.19f)
                lineToRelative(-0.78f, -0.78f)
                lineTo(18f, 18f)
                lineToRelative(-4.59f, -4.59f)
                lineToRelative(-9.82f, -9.82f)
                lineToRelative(-0.78f, -0.78f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                curveTo(1f, 3.2f, 1f, 3.83f, 1.39f, 4.22f)
                lineTo(3f, 5.83f)
                verticalLineTo(19f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(13.17f)
                lineToRelative(1.61f, 1.61f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                curveToRelative(0.39f, -0.39f, 0.39f, -1.03f, 0f, -1.42f)
                close()
                moveTo(6.02f, 18f)
                curveToRelative(-0.42f, 0f, -0.65f, -0.48f, -0.39f, -0.81f)
                lineToRelative(2.49f, -3.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.78f, -0.01f)
                lineToRelative(2.1f, 2.53f)
                lineTo(12.17f, 15f)
                lineToRelative(3f, 3f)
                horizontalLineTo(6.02f)
                close()
                moveToRelative(14.98f, 0.17f)
                lineTo(5.83f, 3f)
                horizontalLineTo(19f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                verticalLineToRelative(13.17f)
                close()
            }
        }.build()
        return _ImageNotSupported!!
    }

@Suppress("ObjectPropertyName")
private var _ImageNotSupported: ImageVector? = null
