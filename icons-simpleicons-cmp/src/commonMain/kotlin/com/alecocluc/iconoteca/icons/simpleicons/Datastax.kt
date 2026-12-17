package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Datastax: ImageVector
    get() {
        if (_Datastax != null) {
            return _Datastax!!
        }
        _Datastax = ImageVector.Builder(
            name = "Datastax",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.863f, 8.818f)
                verticalLineToRelative(6.364f)
                lineToRelative(-2.181f, 1.683f)
                horizontalLineTo(0f)
                verticalLineToRelative(-9.73f)
                horizontalLineToRelative(8.682f)
                lineToRelative(2.181f, 1.683f)
                close()
                moveToRelative(-9.18f, 6.366f)
                horizontalLineToRelative(7.498f)
                verticalLineTo(8.818f)
                horizontalLineTo(1.683f)
                verticalLineToRelative(6.366f)
                close()
                moveToRelative(13.243f, -6.296f)
                verticalLineToRelative(2.26f)
                horizontalLineToRelative(6.919f)
                lineTo(24f, 12.793f)
                verticalLineToRelative(2.318f)
                lineToRelative(-2.155f, 1.646f)
                horizontalLineToRelative(-8.153f)
                verticalLineToRelative(-1.646f)
                horizontalLineToRelative(8.645f)
                verticalLineToRelative(-2.318f)
                horizontalLineToRelative(-6.919f)
                lineToRelative(-2.155f, -1.645f)
                verticalLineToRelative(-2.26f)
                lineToRelative(2.155f, -1.645f)
                horizontalLineToRelative(7.939f)
                verticalLineToRelative(1.645f)
                horizontalLineToRelative(-8.431f)
                close()
            }
        }.build()
        return _Datastax!!
    }

@Suppress("ObjectPropertyName")
private var _Datastax: ImageVector? = null
