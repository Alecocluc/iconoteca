package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.MicExternalOff: ImageVector
    get() {
        if (_MicExternalOff != null) {
            return _MicExternalOff!!
        }
        _MicExternalOff = ImageVector.Builder(
            name = "MicExternalOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 5f)
                curveToRelative(0f, -1.66f, -1.34f, -3f, -3f, -3f)
                curveToRelative(-0.62f, 0f, -1.19f, 0.19f, -1.67f, 0.5f)
                lineToRelative(4.15f, 4.15f)
                curveTo(9.8f, 6.18f, 10f, 5.61f, 10f, 5f)
                close()
                moveToRelative(4f, -1f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(11.17f)
                lineToRelative(2f, 2f)
                verticalLineTo(2f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(7.17f)
                lineToRelative(2f, 2f)
                close()
                moveTo(2.1f, 2.1f)
                lineTo(0.69f, 3.51f)
                lineTo(5.17f, 8f)
                horizontalLineTo(4f)
                lineToRelative(1f, 10f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-5.17f)
                lineToRelative(6.49f, 6.49f)
                lineToRelative(1.41f, -1.41f)
                lineTo(2.1f, 2.1f)
                close()
                moveTo(12f, 20f)
                horizontalLineTo(8f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(1f)
                lineToRelative(0.56f, -5.61f)
                lineTo(12f, 14.83f)
                verticalLineTo(20f)
                close()
            }
        }.build()
        return _MicExternalOff!!
    }

@Suppress("ObjectPropertyName")
private var _MicExternalOff: ImageVector? = null
