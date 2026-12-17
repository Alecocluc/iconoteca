package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.KeyboardDoubleArrowRight: ImageVector
    get() {
        if (_KeyboardDoubleArrowRight != null) {
            return _KeyboardDoubleArrowRight!!
        }
        _KeyboardDoubleArrowRight = ImageVector.Builder(
            name = "KeyboardDoubleArrowRight",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.41f, 6f)
                lineTo(5f, 7.41f)
                lineTo(9.58f, 12f)
                lineTo(5f, 16.59f)
                lineTo(6.41f, 18f)
                lineToRelative(6f, -6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(13f, 6f)
                lineToRelative(-1.41f, 1.41f)
                lineTo(16.17f, 12f)
                lineToRelative(-4.58f, 4.59f)
                lineTo(13f, 18f)
                lineToRelative(6f, -6f)
                close()
            }
        }.build()
        return _KeyboardDoubleArrowRight!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardDoubleArrowRight: ImageVector? = null
