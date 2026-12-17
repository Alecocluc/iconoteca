package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Clion: ImageVector
    get() {
        if (_Clion != null) {
            return _Clion!!
        }
        _Clion = ImageVector.Builder(
            name = "Clion",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(24f)
                verticalLineTo(0f)
                horizontalLineTo(0f)
                close()
                moveToRelative(7.041f, 3f)
                arcToRelative(5.049f, 5.049f, 0f, false, true, 0.219f, 0f)
                curveToRelative(1.86f, 0f, 3f, 0.6f, 3.9f, 1.56f)
                lineTo(9.78f, 6.18f)
                curveTo(9f, 5.46f, 8.22f, 5.04f, 7.26f, 5.04f)
                curveToRelative(-1.68f, 0f, -2.88f, 1.38f, -2.88f, 3.12f)
                curveToRelative(0f, 1.68f, 1.2f, 3.12f, 2.88f, 3.12f)
                curveToRelative(1.14f, 0f, 1.86f, -0.48f, 2.64f, -1.14f)
                lineToRelative(1.38f, 1.38f)
                curveToRelative(-1.02f, 1.08f, -2.16f, 1.8f, -4.08f, 1.8f)
                arcToRelative(5.1f, 5.1f, 0f, false, true, -5.1f, -5.16f)
                arcTo(5.049f, 5.049f, 0f, false, true, 7.04f, 3f)
                close()
                moveToRelative(5.738f, 0.12f)
                horizontalLineTo(15f)
                verticalLineToRelative(8.1f)
                horizontalLineToRelative(4.32f)
                verticalLineToRelative(1.86f)
                horizontalLineToRelative(-6.54f)
                verticalLineTo(3.12f)
                close()
                moveTo(2.28f, 19.5f)
                horizontalLineToRelative(9f)
                verticalLineTo(21f)
                horizontalLineToRelative(-9f)
                verticalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _Clion!!
    }

@Suppress("ObjectPropertyName")
private var _Clion: ImageVector? = null
