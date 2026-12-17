package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonHeart24: ImageVector
    get() {
        if (_PersonHeart24 != null) {
            return _PersonHeart24!!
        }
        _PersonHeart24 = ImageVector.Builder(
            name = "PersonHeart24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.4f, 19.07f)
                arcToRelative(4.47f, 4.47f, 0f, false, true, -0.88f, -5.07f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 14f, 2f, 15f, 2f, 16.25f)
                verticalLineToRelative(0.92f)
                curveToRelative(0f, 0.57f, 0.18f, 1.13f, 0.51f, 1.6f)
                curveTo(4.06f, 20.92f, 6.58f, 22f, 10f, 22f)
                curveToRelative(1.41f, 0f, 2.67f, -0.18f, 3.77f, -0.55f)
                lineToRelative(-2.37f, -2.38f)
                close()
                moveTo(10f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
                moveToRelative(7.04f, 21f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.53f, -0.22f)
                lineToRelative(-4.4f, -4.41f)
                arcToRelative(3.47f, 3.47f, 0f, false, true, 4.9f, -4.9f)
                lineToRelative(0.03f, 0.03f)
                lineToRelative(0.04f, -0.04f)
                arcToRelative(3.47f, 3.47f, 0f, false, true, 4.9f, 4.9f)
                lineToRelative(-4.4f, 4.42f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.54f, 0.22f)
                close()
            }
        }.build()
        return _PersonHeart24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonHeart24: ImageVector? = null
