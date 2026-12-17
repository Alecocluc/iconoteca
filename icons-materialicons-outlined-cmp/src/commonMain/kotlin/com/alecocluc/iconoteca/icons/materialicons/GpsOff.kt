package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.GpsOff: ImageVector
    get() {
        if (_GpsOff != null) {
            return _GpsOff!!
        }
        _GpsOff = ImageVector.Builder(
            name = "GpsOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.94f, 11f)
                arcTo(8.994f, 8.994f, 0f, false, false, 13f, 3.06f)
                verticalLineTo(1f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2.06f)
                curveToRelative(-0.98f, 0.11f, -1.91f, 0.38f, -2.77f, 0.78f)
                lineToRelative(1.53f, 1.53f)
                arcToRelative(6.995f, 6.995f, 0f, false, true, 8.87f, 8.87f)
                lineToRelative(1.53f, 1.53f)
                curveToRelative(0.4f, -0.86f, 0.67f, -1.79f, 0.78f, -2.77f)
                horizontalLineTo(23f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2.06f)
                close()
                moveTo(3f, 4.27f)
                lineToRelative(2.04f, 2.04f)
                arcTo(8.994f, 8.994f, 0f, false, false, 3.06f, 11f)
                horizontalLineTo(1f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2.06f)
                arcTo(8.994f, 8.994f, 0f, false, false, 11f, 20.94f)
                verticalLineTo(23f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2.06f)
                curveToRelative(1.77f, -0.2f, 3.38f, -0.91f, 4.69f, -1.98f)
                lineTo(19.73f, 21f)
                lineToRelative(1.41f, -1.41f)
                lineTo(4.41f, 2.86f)
                lineTo(3f, 4.27f)
                close()
                moveToRelative(13.27f, 13.27f)
                arcToRelative(6.995f, 6.995f, 0f, false, true, -9.81f, -9.81f)
                lineToRelative(9.81f, 9.81f)
                close()
            }
        }.build()
        return _GpsOff!!
    }

@Suppress("ObjectPropertyName")
private var _GpsOff: ImageVector? = null
