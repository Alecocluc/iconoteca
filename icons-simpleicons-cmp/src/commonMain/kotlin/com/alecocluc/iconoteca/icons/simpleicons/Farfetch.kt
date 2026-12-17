package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Farfetch: ImageVector
    get() {
        if (_Farfetch != null) {
            return _Farfetch!!
        }
        _Farfetch = ImageVector.Builder(
            name = "Farfetch",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 10.248f)
                verticalLineTo(6.749f)
                horizontalLineTo(13.586f)
                curveToRelative(-3.062f, 0f, -4.737f, 1.837f, -4.737f, 4.488f)
                verticalLineToRelative(2.231f)
                horizontalLineTo(4.321f)
                verticalLineTo(8.599f)
                curveToRelative(0f, -3.425f, 0.332f, -5.074f, 4.212f, -5.074f)
                horizontalLineTo(24f)
                verticalLineTo(0f)
                horizontalLineTo(6.259f)
                curveTo(2.336f, 0f, 0f, 2.589f, 0f, 6.386f)
                verticalLineTo(24f)
                horizontalLineToRelative(4.321f)
                verticalLineToRelative(-7.033f)
                horizontalLineToRelative(4.527f)
                verticalLineTo(24f)
                horizontalLineToRelative(4.339f)
                verticalLineToRelative(-7.033f)
                horizontalLineTo(24f)
                verticalLineToRelative(-3.499f)
                horizontalLineTo(13.188f)
                verticalLineToRelative(-1.155f)
                curveToRelative(0f, -1.461f, 0.232f, -2.064f, 2.257f, -2.064f)
                horizontalLineTo(24f)
                close()
            }
        }.build()
        return _Farfetch!!
    }

@Suppress("ObjectPropertyName")
private var _Farfetch: ImageVector? = null
