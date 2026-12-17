package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.AirlineSeatLegroomExtra: ImageVector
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
                moveTo(4f, 3f)
                horizontalLineTo(2f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(11f)
                verticalLineToRelative(-2f)
                horizontalLineTo(4f)
                close()
                moveToRelative(18.24f, 12.96f)
                lineToRelative(-2.53f, 1.15f)
                lineToRelative(-3.41f, -6.98f)
                arcTo(2.019f, 2.019f, 0f, false, false, 14.51f, 9f)
                horizontalLineTo(11f)
                verticalLineTo(3f)
                horizontalLineTo(5f)
                verticalLineToRelative(11f)
                horizontalLineToRelative(10f)
                lineToRelative(3.41f, 7f)
                lineToRelative(5.07f, -2.32f)
                lineToRelative(-1.24f, -2.72f)
                close()
            }
        }.build()
        return _AirlineSeatLegroomExtra!!
    }

@Suppress("ObjectPropertyName")
private var _AirlineSeatLegroomExtra: ImageVector? = null
