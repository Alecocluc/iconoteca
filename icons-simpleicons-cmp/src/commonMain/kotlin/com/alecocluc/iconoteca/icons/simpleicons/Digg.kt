package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Digg: ImageVector
    get() {
        if (_Digg != null) {
            return _Digg!!
        }
        _Digg = ImageVector.Builder(
            name = "Digg",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.76f, 8.16f)
                verticalLineToRelative(8.16f)
                horizontalLineToRelative(3.84f)
                verticalLineToRelative(0.96f)
                horizontalLineToRelative(-3.84f)
                verticalLineToRelative(1.92f)
                horizontalLineTo(24f)
                verticalLineTo(8.16f)
                horizontalLineToRelative(-6.24f)
                close()
                moveToRelative(-7.2f, 0f)
                verticalLineToRelative(8.16f)
                horizontalLineToRelative(3.84f)
                verticalLineToRelative(0.96f)
                horizontalLineToRelative(-3.84f)
                verticalLineToRelative(1.92f)
                horizontalLineToRelative(6.24f)
                verticalLineTo(8.16f)
                horizontalLineToRelative(-6.24f)
                close()
                moveTo(3.84f, 4.8f)
                verticalLineToRelative(3.36f)
                horizontalLineTo(0f)
                verticalLineToRelative(8.16f)
                horizontalLineToRelative(6.24f)
                verticalLineTo(4.8f)
                horizontalLineToRelative(-2.4f)
                close()
                moveTo(9.6f, 8.16f)
                horizontalLineTo(7.2f)
                verticalLineToRelative(8.16f)
                horizontalLineToRelative(2.4f)
                verticalLineTo(8.16f)
                close()
                moveToRelative(12f, 6.24f)
                horizontalLineToRelative(-1.44f)
                verticalLineToRelative(-4.32f)
                horizontalLineToRelative(1.44f)
                verticalLineToRelative(4.32f)
                close()
                moveToRelative(-17.76f, 0f)
                horizontalLineTo(2.4f)
                verticalLineToRelative(-4.32f)
                horizontalLineToRelative(1.44f)
                verticalLineToRelative(4.32f)
                close()
                moveToRelative(10.56f, 0f)
                horizontalLineToRelative(-1.44f)
                verticalLineToRelative(-4.32f)
                horizontalLineToRelative(1.44f)
                verticalLineToRelative(4.32f)
                close()
                moveTo(9.6f, 4.8f)
                horizontalLineTo(7.2f)
                verticalLineToRelative(2.4f)
                horizontalLineToRelative(2.4f)
                verticalLineTo(4.8f)
                close()
            }
        }.build()
        return _Digg!!
    }

@Suppress("ObjectPropertyName")
private var _Digg: ImageVector? = null
