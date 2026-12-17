package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.SmartDisplay: ImageVector
    get() {
        if (_SmartDisplay != null) {
            return _SmartDisplay!!
        }
        _SmartDisplay = ImageVector.Builder(
            name = "SmartDisplay",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 4f)
                horizontalLineTo(2f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(20f)
                verticalLineTo(4f)
                close()
                moveTo(9.5f, 16.5f)
                verticalLineToRelative(-9f)
                lineToRelative(7f, 4.5f)
                lineToRelative(-7f, 4.5f)
                close()
            }
        }.build()
        return _SmartDisplay!!
    }

@Suppress("ObjectPropertyName")
private var _SmartDisplay: ImageVector? = null
