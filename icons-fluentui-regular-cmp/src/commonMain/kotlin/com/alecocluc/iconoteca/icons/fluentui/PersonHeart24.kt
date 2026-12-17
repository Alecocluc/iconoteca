package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonHeart24: ImageVector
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
                moveTo(10.1f, 15.5f)
                curveToRelative(0.06f, -0.52f, 0.2f, -1.02f, 0.42f, -1.5f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 14f, 2f, 15f, 2f, 16.25f)
                verticalLineToRelative(0.58f)
                curveToRelative(0f, 0.89f, 0.32f, 1.75f, 0.9f, 2.43f)
                curveTo(4.47f, 21.1f, 6.85f, 22f, 10f, 22f)
                curveToRelative(1.41f, 0f, 2.67f, -0.18f, 3.77f, -0.55f)
                lineToRelative(-1.21f, -1.21f)
                curveToRelative(-0.76f, 0.17f, -1.62f, 0.26f, -2.56f, 0.26f)
                curveToRelative(-2.74f, 0f, -4.7f, -0.75f, -5.96f, -2.21f)
                curveToRelative(-0.34f, -0.41f, -0.54f, -0.93f, -0.54f, -1.46f)
                verticalLineToRelative(-0.58f)
                curveToRelative(0f, -0.42f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(5.86f)
                close()
                moveTo(10f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
                moveTo(17.04f, 23f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.53f, -0.22f)
                lineToRelative(-4.4f, -4.41f)
                arcToRelative(3.47f, 3.47f, 0f, false, true, 4.9f, -4.9f)
                lineToRelative(0.03f, 0.03f)
                lineToRelative(0.04f, -0.03f)
                arcToRelative(3.47f, 3.47f, 0f, false, true, 4.9f, 4.9f)
                lineToRelative(-4.4f, 4.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.54f, 0.23f)
                close()
            }
        }.build()
        return _PersonHeart24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonHeart24: ImageVector? = null
