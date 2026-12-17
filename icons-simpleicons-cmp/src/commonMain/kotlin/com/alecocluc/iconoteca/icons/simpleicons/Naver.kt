package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Naver: ImageVector
    get() {
        if (_Naver != null) {
            return _Naver!!
        }
        _Naver = ImageVector.Builder(
            name = "Naver",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.273f, 12.845f)
                lineTo(7.376f, 0f)
                horizontalLineTo(0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(7.726f)
                verticalLineTo(11.156f)
                lineTo(16.624f, 24f)
                horizontalLineTo(24f)
                verticalLineTo(0f)
                horizontalLineToRelative(-7.727f)
                verticalLineToRelative(12.845f)
                close()
            }
        }.build()
        return _Naver!!
    }

@Suppress("ObjectPropertyName")
private var _Naver: ImageVector? = null
