package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Diamond: ImageVector
    get() {
        if (_Diamond != null) {
            return _Diamond!!
        }
        _Diamond = ImageVector.Builder(
            name = "Diamond",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.16f, 3f)
                horizontalLineToRelative(-0.32f)
                lineTo(9.21f, 8.25f)
                horizontalLineToRelative(5.58f)
                close()
                moveToRelative(4.3f, 5.25f)
                horizontalLineToRelative(5.16f)
                lineTo(19f, 3f)
                horizontalLineToRelative(-5.16f)
                close()
                moveToRelative(4.92f, 1.5f)
                horizontalLineToRelative(-8.63f)
                verticalLineTo(20.1f)
                close()
                moveTo(11.25f, 20.1f)
                verticalLineTo(9.75f)
                horizontalLineTo(2.62f)
                close()
                moveTo(7.54f, 8.25f)
                lineTo(10.16f, 3f)
                horizontalLineTo(5f)
                lineTo(2.38f, 8.25f)
                close()
            }
        }.build()
        return _Diamond!!
    }

@Suppress("ObjectPropertyName")
private var _Diamond: ImageVector? = null
