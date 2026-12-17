package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.KeyboardBackspace: ImageVector
    get() {
        if (_KeyboardBackspace != null) {
            return _KeyboardBackspace!!
        }
        _KeyboardBackspace = ImageVector.Builder(
            name = "KeyboardBackspace",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 11f)
                horizontalLineTo(6.83f)
                lineToRelative(3.58f, -3.59f)
                lineTo(9f, 6f)
                lineToRelative(-6f, 6f)
                lineToRelative(6f, 6f)
                lineToRelative(1.41f, -1.41f)
                lineTo(6.83f, 13f)
                horizontalLineTo(21f)
                verticalLineToRelative(-2f)
                close()
            }
        }.build()
        return _KeyboardBackspace!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardBackspace: ImageVector? = null
