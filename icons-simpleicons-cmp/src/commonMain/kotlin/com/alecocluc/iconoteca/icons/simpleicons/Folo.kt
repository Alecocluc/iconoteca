package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Folo: ImageVector
    get() {
        if (_Folo != null) {
            return _Folo!!
        }
        _Folo = ImageVector.Builder(
            name = "Folo",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.382f, 0f)
                horizontalLineToRelative(13.236f)
                arcTo(5.37f, 5.37f, 0f, false, true, 24f, 5.383f)
                verticalLineToRelative(13.235f)
                arcTo(5.37f, 5.37f, 0f, false, true, 18.618f, 24f)
                horizontalLineTo(5.382f)
                arcTo(5.37f, 5.37f, 0f, false, true, 0f, 18.618f)
                verticalLineTo(5.383f)
                arcTo(5.37f, 5.37f, 0f, false, true, 5.382f, 0.001f)
                close()
                moveToRelative(7.887f, 17.31f)
                arcToRelative(1.813f, 1.813f, 0f, true, false, -3.626f, 0.002f)
                arcToRelative(1.813f, 1.813f, 0f, false, false, 3.626f, -0.002f)
                moveToRelative(-0.535f, -6.527f)
                horizontalLineTo(7.213f)
                arcToRelative(1.813f, 1.813f, 0f, true, false, 0f, 3.624f)
                horizontalLineToRelative(5.521f)
                arcToRelative(1.813f, 1.813f, 0f, true, false, 0f, -3.624f)
                moveToRelative(4.417f, -4.712f)
                horizontalLineTo(8.87f)
                arcToRelative(1.813f, 1.813f, 0f, true, false, 0f, 3.625f)
                horizontalLineToRelative(8.283f)
                arcToRelative(1.813f, 1.813f, 0f, true, false, 0f, -3.624f)
                close()
            }
        }.build()
        return _Folo!!
    }

@Suppress("ObjectPropertyName")
private var _Folo: ImageVector? = null
