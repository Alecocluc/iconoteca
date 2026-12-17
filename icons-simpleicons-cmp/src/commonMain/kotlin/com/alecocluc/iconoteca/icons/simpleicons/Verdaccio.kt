package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Verdaccio: ImageVector
    get() {
        if (_Verdaccio != null) {
            return _Verdaccio!!
        }
        _Verdaccio = ImageVector.Builder(
            name = "Verdaccio",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.376f, 9.84f)
                lineTo(18.72f, 7.2f)
                horizontalLineToRelative(-4.8f)
                verticalLineToRelative(0.566f)
                horizontalLineToRelative(0.864f)
                lineToRelative(-0.192f, 0.377f)
                horizontalLineTo(12.96f)
                verticalLineToRelative(0.566f)
                horizontalLineToRelative(1.344f)
                lineToRelative(-0.288f, 0.565f)
                horizontalLineTo(12f)
                verticalLineToRelative(0.566f)
                horizontalLineToRelative(1.728f)
                close()
                moveToRelative(-4.255f, 8.64f)
                lineToRelative(3.68f, -7.265f)
                horizontalLineToRelative(-3.68f)
                lineToRelative(-1.064f, 2.103f)
                lineTo(8.959f, 7.2f)
                horizontalLineTo(5.28f)
                lineToRelative(5.712f, 11.28f)
                close()
                moveTo(8.88f, 0f)
                horizontalLineToRelative(6.24f)
                arcTo(8.86f, 8.86f, 0f, false, true, 24f, 8.88f)
                verticalLineToRelative(6.24f)
                arcTo(8.86f, 8.86f, 0f, false, true, 15.12f, 24f)
                horizontalLineTo(8.88f)
                arcTo(8.86f, 8.86f, 0f, false, true, 0f, 15.12f)
                verticalLineTo(8.88f)
                arcTo(8.86f, 8.86f, 0f, false, true, 8.88f, 0f)
                close()
            }
        }.build()
        return _Verdaccio!!
    }

@Suppress("ObjectPropertyName")
private var _Verdaccio: ImageVector? = null
