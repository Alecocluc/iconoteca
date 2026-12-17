package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Houzz: ImageVector
    get() {
        if (_Houzz != null) {
            return _Houzz!!
        }
        _Houzz = ImageVector.Builder(
            name = "Houzz",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.27f, 0f)
                verticalLineTo(24f)
                horizontalLineTo(9.32f)
                verticalLineTo(16.44f)
                horizontalLineTo(14.68f)
                verticalLineTo(24f)
                horizontalLineTo(22.73f)
                verticalLineTo(10.37f)
                lineTo(6.61f, 5.75f)
                verticalLineTo(0f)
                horizontalLineTo(1.27f)
                close()
            }
        }.build()
        return _Houzz!!
    }

@Suppress("ObjectPropertyName")
private var _Houzz: ImageVector? = null
