package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Modelscope: ImageVector
    get() {
        if (_Modelscope != null) {
            return _Modelscope!!
        }
        _Modelscope = ImageVector.Builder(
            name = "Modelscope",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.667f, 5.333f)
                verticalLineTo(8f)
                horizontalLineTo(0f)
                verticalLineToRelative(5.333f)
                horizontalLineToRelative(2.667f)
                verticalLineToRelative(-2.666f)
                horizontalLineTo(0.5f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(2.166f)
                verticalLineToRelative(2.166f)
                horizontalLineToRelative(2.666f)
                verticalLineTo(8f)
                horizontalLineTo(8f)
                verticalLineTo(5.333f)
                close()
                moveToRelative(0f, 8f)
                verticalLineToRelative(5.334f)
                horizontalLineTo(8f)
                verticalLineTo(16f)
                horizontalLineTo(5.333f)
                verticalLineToRelative(-2.667f)
                close()
                moveToRelative(13.333f, -8f)
                verticalLineTo(8f)
                horizontalLineToRelative(2.667f)
                verticalLineToRelative(2.667f)
                horizontalLineToRelative(2.666f)
                verticalLineTo(8.5f)
                horizontalLineTo(23.5f)
                verticalLineToRelative(2.166f)
                horizontalLineToRelative(-2.166f)
                verticalLineToRelative(2.666f)
                horizontalLineTo(24f)
                verticalLineTo(8f)
                horizontalLineToRelative(-2.667f)
                verticalLineTo(5.333f)
                close()
                moveToRelative(5.333f, 8f)
                horizontalLineToRelative(-2.666f)
                verticalLineTo(16f)
                horizontalLineTo(16f)
                verticalLineToRelative(2.667f)
                horizontalLineToRelative(5.333f)
                close()
                moveTo(8f, 10.667f)
                verticalLineToRelative(2.666f)
                horizontalLineToRelative(2.667f)
                verticalLineToRelative(-2.666f)
                close()
                moveToRelative(2.667f, 2.666f)
                verticalLineTo(16f)
                horizontalLineToRelative(2.666f)
                verticalLineToRelative(-2.667f)
                close()
                moveToRelative(2.666f, 0f)
                horizontalLineTo(16f)
                verticalLineToRelative(-2.666f)
                horizontalLineToRelative(-2.667f)
                close()
            }
        }.build()
        return _Modelscope!!
    }

@Suppress("ObjectPropertyName")
private var _Modelscope: ImageVector? = null
