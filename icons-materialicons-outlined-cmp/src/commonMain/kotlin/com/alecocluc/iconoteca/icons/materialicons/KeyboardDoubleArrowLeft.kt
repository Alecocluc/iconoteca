package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.KeyboardDoubleArrowLeft: ImageVector
    get() {
        if (_KeyboardDoubleArrowLeft != null) {
            return _KeyboardDoubleArrowLeft!!
        }
        _KeyboardDoubleArrowLeft = ImageVector.Builder(
            name = "KeyboardDoubleArrowLeft",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.59f, 18f)
                lineTo(19f, 16.59f)
                lineTo(14.42f, 12f)
                lineTo(19f, 7.41f)
                lineTo(17.59f, 6f)
                lineToRelative(-6f, 6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(11f, 18f)
                lineToRelative(1.41f, -1.41f)
                lineTo(7.83f, 12f)
                lineToRelative(4.58f, -4.59f)
                lineTo(11f, 6f)
                lineToRelative(-6f, 6f)
                close()
            }
        }.build()
        return _KeyboardDoubleArrowLeft!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardDoubleArrowLeft: ImageVector? = null
