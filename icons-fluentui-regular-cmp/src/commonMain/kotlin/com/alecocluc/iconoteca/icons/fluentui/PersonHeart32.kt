package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonHeart32: ImageVector
    get() {
        if (_PersonHeart32 != null) {
            return _PersonHeart32!!
        }
        _PersonHeart32 = ImageVector.Builder(
            name = "PersonHeart32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 9f)
                arcTo(7f, 7f, 0f, true, true, 9f, 9f)
                arcToRelative(7f, 7f, 0f, false, true, 14f, 0f)
                close()
                moveToRelative(-2f, 0f)
                arcToRelative(5f, 5f, 0f, true, false, -10f, 0f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                close()
                moveTo(7.5f, 18f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4f, 21.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 2.4f, 1.52f, 4.42f, 3.68f, 5.8f)
                arcTo(15.67f, 15.67f, 0f, false, false, 16f, 30f)
                curveToRelative(1.24f, 0f, 2.43f, -0.12f, 3.56f, -0.35f)
                lineToRelative(-1.64f, -1.76f)
                curveToRelative(-0.62f, 0.07f, -1.26f, 0.11f, -1.92f, 0.11f)
                curveToRelative(-2.88f, 0f, -5.43f, -0.74f, -7.24f, -1.9f)
                curveTo(6.94f, 24.96f, 6f, 23.48f, 6f, 22f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(6.39f)
                curveToRelative(0.16f, -0.7f, 0.46f, -1.4f, 0.9f, -2f)
                horizontalLineTo(7.5f)
                close()
                moveToRelative(14.89f, 0.57f)
                lineToRelative(0.6f, 0.77f)
                lineToRelative(0.61f, -0.77f)
                arcToRelative(4.1f, 4.1f, 0f, false, true, 6.09f, -0.42f)
                arcToRelative(4.3f, 4.3f, 0f, false, true, 0.16f, 6.03f)
                lineToRelative(-6.09f, 6.49f)
                curveToRelative(-0.41f, 0.44f, -1.11f, 0.44f, -1.53f, 0f)
                lineToRelative(-6.08f, -6.5f)
                arcToRelative(4.3f, 4.3f, 0f, false, true, 0.16f, -6.01f)
                arcToRelative(4.1f, 4.1f, 0f, false, true, 6.08f, 0.41f)
                close()
                moveTo(20.95f, 29.3f)
                lineToRelative(-1.56f, -1.66f)
                close()
            }
        }.build()
        return _PersonHeart32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonHeart32: ImageVector? = null
