package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Replicate: ImageVector
    get() {
        if (_Replicate != null) {
            return _Replicate!!
        }
        _Replicate = ImageVector.Builder(
            name = "Replicate",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 10.262f)
                verticalLineToRelative(2.712f)
                horizontalLineToRelative(-9.518f)
                verticalLineTo(24f)
                horizontalLineToRelative(-3.034f)
                verticalLineTo(10.262f)
                close()
                moveToRelative(0f, -5.131f)
                verticalLineToRelative(2.717f)
                horizontalLineTo(8.755f)
                verticalLineTo(24f)
                horizontalLineTo(5.722f)
                verticalLineTo(5.131f)
                close()
                moveTo(24f, 0f)
                verticalLineToRelative(2.717f)
                horizontalLineTo(3.034f)
                verticalLineTo(24f)
                horizontalLineTo(0f)
                verticalLineTo(0f)
                close()
            }
        }.build()
        return _Replicate!!
    }

@Suppress("ObjectPropertyName")
private var _Replicate: ImageVector? = null
