package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.KeyboardTab: ImageVector
    get() {
        if (_KeyboardTab != null) {
            return _KeyboardTab!!
        }
        _KeyboardTab = ImageVector.Builder(
            name = "KeyboardTab",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.59f, 7.41f)
                lineTo(15.17f, 11f)
                horizontalLineTo(1f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(14.17f)
                lineToRelative(-3.59f, 3.59f)
                lineTo(13f, 18f)
                lineToRelative(6f, -6f)
                lineToRelative(-6f, -6f)
                lineToRelative(-1.41f, 1.41f)
                close()
                moveTo(20f, 6f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(2f)
                verticalLineTo(6f)
                horizontalLineToRelative(-2f)
                close()
            }
        }.build()
        return _KeyboardTab!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardTab: ImageVector? = null
