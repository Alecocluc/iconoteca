package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.KeyboardDoubleArrowUp: ImageVector
    get() {
        if (_KeyboardDoubleArrowUp != null) {
            return _KeyboardDoubleArrowUp!!
        }
        _KeyboardDoubleArrowUp = ImageVector.Builder(
            name = "KeyboardDoubleArrowUp",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 17.59f)
                lineTo(7.41f, 19f)
                lineTo(12f, 14.42f)
                lineTo(16.59f, 19f)
                lineTo(18f, 17.59f)
                lineToRelative(-6f, -6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(6f, 11f)
                lineToRelative(1.41f, 1.41f)
                lineTo(12f, 7.83f)
                lineToRelative(4.59f, 4.58f)
                lineTo(18f, 11f)
                lineToRelative(-6f, -6f)
                close()
            }
        }.build()
        return _KeyboardDoubleArrowUp!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardDoubleArrowUp: ImageVector? = null
