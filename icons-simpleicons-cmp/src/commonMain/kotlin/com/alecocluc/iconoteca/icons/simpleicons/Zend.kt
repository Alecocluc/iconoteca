package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Zend: ImageVector
    get() {
        if (_Zend != null) {
            return _Zend!!
        }
        _Zend = ImageVector.Builder(
            name = "Zend",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 0.467f)
                lineTo(9.01f, 20.217f)
                horizontalLineTo(20.54f)
                arcTo(3.46f, 3.46f, 0f, false, false, 24f, 16.757f)
                verticalLineTo(0.468f)
                close()
                moveTo(3.459f, 3.783f)
                curveTo(1.585f, 3.783f, 0f, 5.153f, 0f, 7.1f)
                verticalLineToRelative(16.433f)
                lineToRelative(15.063f, -19.75f)
                horizontalLineTo(3.459f)
                close()
            }
        }.build()
        return _Zend!!
    }

@Suppress("ObjectPropertyName")
private var _Zend: ImageVector? = null
