package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonHeart32: ImageVector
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
                moveTo(16f, 16f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, -14f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, 14f)
                close()
                moveToRelative(-8.5f, 2f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4f, 21.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 2.4f, 1.52f, 4.42f, 3.68f, 5.8f)
                arcTo(15.67f, 15.67f, 0f, false, false, 16f, 30f)
                curveToRelative(1.24f, 0f, 2.43f, -0.12f, 3.56f, -0.35f)
                lineToRelative(-4.32f, -4.62f)
                arcToRelative(5.56f, 5.56f, 0f, false, true, -0.45f, -7.03f)
                horizontalLineTo(7.5f)
                close()
                moveToRelative(8.65f, 6.17f)
                lineToRelative(6.08f, 6.5f)
                curveToRelative(0.42f, 0.44f, 1.12f, 0.44f, 1.53f, 0f)
                lineToRelative(6.09f, -6.5f)
                arcToRelative(4.3f, 4.3f, 0f, false, false, -0.16f, -6.02f)
                arcToRelative(4.1f, 4.1f, 0f, false, false, -6.09f, 0.42f)
                lineToRelative(-0.6f, 0.77f)
                lineToRelative(-0.61f, -0.77f)
                arcToRelative(4.1f, 4.1f, 0f, false, false, -6.08f, -0.41f)
                arcToRelative(4.3f, 4.3f, 0f, false, false, -0.16f, 6.01f)
                close()
                moveToRelative(4.8f, 5.13f)
                lineToRelative(-4.8f, -5.13f)
                curveToRelative(-0.2f, -0.2f, -0.37f, -0.44f, -0.52f, -0.68f)
            }
        }.build()
        return _PersonHeart32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonHeart32: ImageVector? = null
