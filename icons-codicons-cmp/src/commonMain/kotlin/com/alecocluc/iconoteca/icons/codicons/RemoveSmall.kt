package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.RemoveSmall: ImageVector
    get() {
        if (_RemoveSmall != null) {
            return _RemoveSmall!!
        }
        _RemoveSmall = ImageVector.Builder(
            name = "RemoveSmall",
            defaultWidth = 11.dp,
            defaultHeight = 11.dp,
            viewportWidth = 11f,
            viewportHeight = 11f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 6f)
                horizontalLineTo(0.5f)
                curveTo(0.224f, 6f, 0f, 5.776f, 0f, 5.5f)
                curveTo(0f, 5.224f, 0.224f, 5f, 0.5f, 5f)
                horizontalLineTo(10.5f)
                curveTo(10.776f, 5f, 11f, 5.224f, 11f, 5.5f)
                curveTo(11f, 5.776f, 10.776f, 6f, 10.5f, 6f)
                close()
            }
        }.build()
        return _RemoveSmall!!
    }

@Suppress("ObjectPropertyName")
private var _RemoveSmall: ImageVector? = null
