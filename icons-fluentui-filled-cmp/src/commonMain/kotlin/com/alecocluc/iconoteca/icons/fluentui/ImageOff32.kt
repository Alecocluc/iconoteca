package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageOff32: ImageVector
    get() {
        if (_ImageOff32 != null) {
            return _ImageOff32!!
        }
        _ImageOff32 = ImageVector.Builder(
            name = "ImageOff32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(26.9f, 28.31f)
                lineToRelative(1.4f, 1.4f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.42f)
                lineToRelative(-26f, -26f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineToRelative(1.39f, 1.4f)
                curveTo(3.25f, 5.8f, 3f, 6.61f, 3f, 7.5f)
                verticalLineToRelative(17f)
                curveToRelative(0f, 0.85f, 0.24f, 1.64f, 0.64f, 2.32f)
                lineToRelative(10.6f, -10.59f)
                lineToRelative(0.3f, -0.27f)
                lineToRelative(1.55f, 1.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.44f, 0.14f)
                lineTo(5.03f, 28.26f)
                curveToRelative(0.71f, 0.47f, 1.56f, 0.74f, 2.47f, 0.74f)
                horizontalLineToRelative(17f)
                curveToRelative(0.88f, 0f, 1.7f, -0.25f, 2.4f, -0.69f)
                close()
                moveToRelative(2.01f, -2.93f)
                curveToRelative(0.06f, -0.29f, 0.09f, -0.58f, 0.09f, -0.88f)
                verticalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, false, 24.5f, 3f)
                horizontalLineToRelative(-17f)
                curveToRelative(-0.3f, 0f, -0.6f, 0.03f, -0.88f, 0.09f)
                lineToRelative(22.3f, 22.29f)
                close()
                moveTo(25f, 10f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
            }
        }.build()
        return _ImageOff32!!
    }

@Suppress("ObjectPropertyName")
private var _ImageOff32: ImageVector? = null
