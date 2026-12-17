package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.KeyboardDoubleArrowDown: ImageVector
    get() {
        if (_KeyboardDoubleArrowDown != null) {
            return _KeyboardDoubleArrowDown!!
        }
        _KeyboardDoubleArrowDown = ImageVector.Builder(
            name = "KeyboardDoubleArrowDown",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 6.41f)
                lineTo(16.59f, 5f)
                lineTo(12f, 9.58f)
                lineTo(7.41f, 5f)
                lineTo(6f, 6.41f)
                lineToRelative(6f, 6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(18f, 13f)
                lineToRelative(-1.41f, -1.41f)
                lineTo(12f, 16.17f)
                lineToRelative(-4.59f, -4.58f)
                lineTo(6f, 13f)
                lineToRelative(6f, 6f)
                close()
            }
        }.build()
        return _KeyboardDoubleArrowDown!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardDoubleArrowDown: ImageVector? = null
