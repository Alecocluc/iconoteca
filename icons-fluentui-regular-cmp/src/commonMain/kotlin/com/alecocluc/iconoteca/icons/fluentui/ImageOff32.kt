package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ImageOff32: ImageVector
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
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 29f)
                horizontalLineToRelative(17f)
                curveToRelative(0.88f, 0f, 1.7f, -0.25f, 2.4f, -0.69f)
                close()
                moveToRelative(-10.8f, -10.8f)
                lineToRelative(9.31f, 9.32f)
                curveToRelative(-0.28f, 0.1f, -0.59f, 0.17f, -0.91f, 0.17f)
                horizontalLineToRelative(-17f)
                curveToRelative(-0.35f, 0f, -0.7f, -0.07f, -1f, -0.2f)
                lineToRelative(9.15f, -9.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.44f, -0.14f)
                close()
                moveToRelative(-1.55f, -1.55f)
                curveToRelative(-0.11f, 0.08f, -0.22f, 0.17f, -0.32f, 0.27f)
                lineToRelative(-9.09f, 9.1f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5f, 24.5f)
                verticalLineToRelative(-17f)
                curveToRelative(0f, -0.32f, 0.06f, -0.63f, 0.17f, -0.91f)
                lineToRelative(9.38f, 9.37f)
                close()
                moveTo(27f, 7.5f)
                verticalLineToRelative(15.97f)
                lineToRelative(1.91f, 1.9f)
                curveToRelative(0.06f, -0.28f, 0.09f, -0.57f, 0.09f, -0.87f)
                verticalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, false, 24.5f, 3f)
                horizontalLineToRelative(-17f)
                curveToRelative(-0.3f, 0f, -0.6f, 0.03f, -0.88f, 0.09f)
                lineTo(8.53f, 5f)
                horizontalLineTo(24.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 27f, 7.5f)
                close()
                moveTo(18f, 11f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -7f, 0f)
                close()
                moveToRelative(3.5f, -1.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
            }
        }.build()
        return _ImageOff32!!
    }

@Suppress("ObjectPropertyName")
private var _ImageOff32: ImageVector? = null
