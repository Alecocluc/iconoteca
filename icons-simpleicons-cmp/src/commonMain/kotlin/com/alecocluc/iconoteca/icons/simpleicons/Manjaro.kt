package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Manjaro: ImageVector
    get() {
        if (_Manjaro != null) {
            return _Manjaro!!
        }
        _Manjaro = ImageVector.Builder(
            name = "Manjaro",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.182f, 0f)
                arcTo(2.177f, 2.177f, 0f, false, false, 0f, 2.182f)
                verticalLineToRelative(19.636f)
                curveTo(0f, 23.027f, 0.973f, 24f, 2.182f, 24f)
                horizontalLineToRelative(4.363f)
                verticalLineTo(6.545f)
                horizontalLineToRelative(8.728f)
                verticalLineTo(0f)
                close()
                moveToRelative(15.273f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(4.363f)
                arcTo(2.177f, 2.177f, 0f, false, false, 24f, 21.818f)
                verticalLineTo(2.182f)
                arcTo(2.177f, 2.177f, 0f, false, false, 21.818f, 0f)
                close()
                moveTo(8.727f, 8.727f)
                verticalLineTo(24f)
                horizontalLineToRelative(6.546f)
                verticalLineTo(8.727f)
                close()
            }
        }.build()
        return _Manjaro!!
    }

@Suppress("ObjectPropertyName")
private var _Manjaro: ImageVector? = null
