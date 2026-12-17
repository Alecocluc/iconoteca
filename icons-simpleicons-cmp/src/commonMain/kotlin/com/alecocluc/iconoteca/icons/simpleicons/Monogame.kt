package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Monogame: ImageVector
    get() {
        if (_Monogame != null) {
            return _Monogame!!
        }
        _Monogame = ImageVector.Builder(
            name = "Monogame",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 10.356f)
                verticalLineTo(7.083f)
                arcToRelative(7.083f, 7.083f, 0f, false, false, -12f, -5.098f)
                arcTo(7.083f, 7.083f, 0f, false, false, 0f, 7.083f)
                verticalLineToRelative(9.834f)
                arcTo(7.083f, 7.083f, 0f, false, false, 7.083f, 24f)
                horizontalLineToRelative(9.834f)
                arcToRelative(7.083f, 7.083f, 0f, false, false, 7.07f, -7.51f)
                horizontalLineTo(24f)
                verticalLineToRelative(-4.332f)
                horizontalLineTo(9.834f)
                verticalLineToRelative(4.332f)
                horizontalLineToRelative(9.834f)
                verticalLineToRelative(0.427f)
                arcToRelative(2.751f, 2.751f, 0f, false, true, -2.751f, 2.751f)
                horizontalLineTo(7.083f)
                arcToRelative(2.751f, 2.751f, 0f, false, true, -2.751f, -2.751f)
                verticalLineTo(7.083f)
                arcToRelative(2.751f, 2.751f, 0f, true, true, 5.502f, 0f)
                verticalLineToRelative(3.273f)
                horizontalLineToRelative(4.332f)
                verticalLineTo(7.083f)
                arcToRelative(2.751f, 2.751f, 0f, true, true, 5.502f, 0f)
                verticalLineToRelative(3.273f)
                close()
            }
        }.build()
        return _Monogame!!
    }

@Suppress("ObjectPropertyName")
private var _Monogame: ImageVector? = null
