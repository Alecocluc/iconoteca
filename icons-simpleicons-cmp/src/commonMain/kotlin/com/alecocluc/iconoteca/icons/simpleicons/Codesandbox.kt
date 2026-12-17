package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Codesandbox: ImageVector
    get() {
        if (_Codesandbox != null) {
            return _Codesandbox!!
        }
        _Codesandbox = ImageVector.Builder(
            name = "Codesandbox",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 24f)
                horizontalLineTo(24f)
                verticalLineTo(0f)
                horizontalLineTo(0f)
                verticalLineTo(2.45455f)
                horizontalLineTo(21.5455f)
                verticalLineTo(21.5455f)
                horizontalLineTo(2.45455f)
                verticalLineTo(0f)
                horizontalLineTo(0f)
                close()
            }
        }.build()
        return _Codesandbox!!
    }

@Suppress("ObjectPropertyName")
private var _Codesandbox: ImageVector? = null
