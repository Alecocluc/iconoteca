package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.ArrowRightAlt: ImageVector
    get() {
        if (_ArrowRightAlt != null) {
            return _ArrowRightAlt!!
        }
        _ArrowRightAlt = ImageVector.Builder(
            name = "ArrowRightAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.01f, 11f)
                horizontalLineTo(4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(12.01f)
                verticalLineToRelative(3f)
                lineTo(20f, 12f)
                lineToRelative(-3.99f, -4f)
                verticalLineToRelative(3f)
                close()
            }
        }.build()
        return _ArrowRightAlt!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRightAlt: ImageVector? = null
