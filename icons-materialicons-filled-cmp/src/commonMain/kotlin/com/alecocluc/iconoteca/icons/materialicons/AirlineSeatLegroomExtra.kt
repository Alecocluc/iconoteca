package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.AirlineSeatLegroomExtra: ImageVector
    get() {
        if (_AirlineSeatLegroomExtra != null) {
            return _AirlineSeatLegroomExtra!!
        }
        _AirlineSeatLegroomExtra = ImageVector.Builder(
            name = "AirlineSeatLegroomExtra",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 12f)
                verticalLineTo(3f)
                horizontalLineTo(2f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 2.76f, 2.24f, 5f, 5f, 5f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-2f)
                horizontalLineTo(7f)
                curveToRelative(-1.66f, 0f, -3f, -1.34f, -3f, -3f)
                close()
                moveToRelative(18.83f, 5.24f)
                curveToRelative(-0.38f, -0.72f, -1.29f, -0.97f, -2.03f, -0.63f)
                lineToRelative(-1.09f, 0.5f)
                lineToRelative(-3.41f, -6.98f)
                arcToRelative(2.01f, 2.01f, 0f, false, false, -1.79f, -1.12f)
                lineTo(11f, 9f)
                verticalLineTo(3f)
                horizontalLineTo(5f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 1.66f, 1.34f, 3f, 3f, 3f)
                horizontalLineToRelative(7f)
                lineToRelative(3.41f, 7f)
                lineToRelative(3.72f, -1.7f)
                curveToRelative(0.77f, -0.36f, 1.1f, -1.3f, 0.7f, -2.06f)
                close()
            }
        }.build()
        return _AirlineSeatLegroomExtra!!
    }

@Suppress("ObjectPropertyName")
private var _AirlineSeatLegroomExtra: ImageVector? = null
