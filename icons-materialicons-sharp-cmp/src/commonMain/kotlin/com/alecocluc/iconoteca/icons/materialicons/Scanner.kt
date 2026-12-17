package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Scanner: ImageVector
    get() {
        if (_Scanner != null) {
            return _Scanner!!
        }
        _Scanner = ImageVector.Builder(
            name = "Scanner",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(4.2f, 5f)
                lineToRelative(-0.7f, 1.9f)
                lineTo(17.6f, 12f)
                horizontalLineTo(3f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(-8.86f)
                lineTo(4.2f, 5f)
                close()
                moveTo(7f, 17f)
                horizontalLineTo(5f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(12f, 0f)
                horizontalLineTo(9f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _Scanner!!
    }

@Suppress("ObjectPropertyName")
private var _Scanner: ImageVector? = null
