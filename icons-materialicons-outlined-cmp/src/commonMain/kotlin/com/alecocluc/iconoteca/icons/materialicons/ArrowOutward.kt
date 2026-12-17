package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.ArrowOutward: ImageVector
    get() {
        if (_ArrowOutward != null) {
            return _ArrowOutward!!
        }
        _ArrowOutward = ImageVector.Builder(
            name = "ArrowOutward",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(8.59f)
                lineTo(5f, 17.59f)
                lineTo(6.41f, 19f)
                lineTo(16f, 9.41f)
                verticalLineTo(18f)
                horizontalLineToRelative(2f)
                verticalLineTo(6f)
                close()
            }
        }.build()
        return _ArrowOutward!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowOutward: ImageVector? = null
