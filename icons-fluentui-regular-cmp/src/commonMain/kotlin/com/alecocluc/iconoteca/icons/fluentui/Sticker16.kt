package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Sticker16: ImageVector
    get() {
        if (_Sticker16 != null) {
            return _Sticker16!!
        }
        _Sticker16 = ImageVector.Builder(
            name = "Sticker16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 6f, 5f)
                close()
                moveToRelative(4f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(1.5f, -3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineToRelative(4.17f)
                curveToRelative(0f, 0.66f, -0.26f, 1.3f, -0.73f, 1.77f)
                lineToRelative(-2.83f, 2.83f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -1.77f, 0.73f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                close()
                moveToRelative(-7f, 1f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(4.17f)
                curveToRelative(0.11f, 0f, 0.22f, -0.01f, 0.33f, -0.04f)
                verticalLineToRelative(-1.54f)
                curveToRelative(-0.3f, 0.05f, -0.64f, 0.08f, -1f, 0.08f)
                arcToRelative(4.03f, 4.03f, 0f, false, true, -2.28f, -0.58f)
                curveToRelative(-0.23f, -0.16f, -0.39f, -0.32f, -0.5f, -0.44f)
                curveToRelative(-0.1f, -0.13f, -0.14f, -0.21f, -0.17f, -0.26f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.9f, -0.44f)
                curveToRelative(-0.01f, -0.02f, 0f, -0.01f, 0f, 0f)
                curveToRelative(0.02f, 0.03f, 0.11f, 0.16f, 0.33f, 0.3f)
                curveToRelative(0.28f, 0.2f, 0.8f, 0.42f, 1.72f, 0.42f)
                curveToRelative(0.37f, 0f, 0.7f, -0.04f, 1f, -0.1f)
                verticalLineToRelative(-0.03f)
                arcTo(1.5f, 1.5f, 0f, false, true, 10.5f, 9f)
                horizontalLineToRelative(2.46f)
                curveToRelative(0.03f, -0.1f, 0.04f, -0.22f, 0.04f, -0.33f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(6f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(1.8f)
                lineToRelative(2.3f, -2.3f)
                horizontalLineToRelative(-1.8f)
                close()
            }
        }.build()
        return _Sticker16!!
    }

@Suppress("ObjectPropertyName")
private var _Sticker16: ImageVector? = null
