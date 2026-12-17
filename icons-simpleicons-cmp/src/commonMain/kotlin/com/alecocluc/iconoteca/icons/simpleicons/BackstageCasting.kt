package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.BackstageCasting: ImageVector
    get() {
        if (_BackstageCasting != null) {
            return _BackstageCasting!!
        }
        _BackstageCasting = ImageVector.Builder(
            name = "BackstageCasting",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.2f, 0f)
                verticalLineToRelative(0.056f)
                arcToRelative(5.997f, 5.997f, 0f, false, true, 0f, 11.886f)
                verticalLineToRelative(0.113f)
                arcToRelative(5.997f, 5.997f, 0f, false, true, 0f, 11.886f)
                verticalLineToRelative(0.056f)
                horizontalLineToRelative(12.552f)
                verticalLineTo(0f)
                close()
                moveTo(1.248f, 0f)
                verticalLineToRelative(24f)
                horizontalLineTo(9.54f)
                verticalLineTo(0f)
                close()
            }
        }.build()
        return _BackstageCasting!!
    }

@Suppress("ObjectPropertyName")
private var _BackstageCasting: ImageVector? = null
