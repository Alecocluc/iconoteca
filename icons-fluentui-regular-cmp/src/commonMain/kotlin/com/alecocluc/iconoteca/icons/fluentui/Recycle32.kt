package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Recycle32: ImageVector
    get() {
        if (_Recycle32 != null) {
            return _Recycle32!!
        }
        _Recycle32 = ImageVector.Builder(
            name = "Recycle32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.18f, 5.28f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -4.36f, 0f)
                lineToRelative(-2.9f, 5.18f)
                lineToRelative(-1.79f, -0.9f)
                lineToRelative(2.94f, -5.26f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 7.86f, 0f)
                lineToRelative(2.74f, 4.9f)
                lineToRelative(0.36f, -1.44f)
                arcToRelative(1f, 1f, 0f, false, true, 1.94f, 0.48f)
                lineToRelative(-1f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, -1.21f, 0.73f)
                lineToRelative(-4f, -1f)
                arcToRelative(1f, 1f, 0f, true, true, 0.48f, -1.94f)
                lineToRelative(1.86f, 0.46f)
                lineToRelative(-2.92f, -5.21f)
                close()
                moveToRelative(5.4f, 9.68f)
                lineToRelative(1.8f, -0.9f)
                lineToRelative(4.04f, 7.24f)
                curveToRelative(1.68f, 3f, -0.49f, 6.7f, -3.92f, 6.7f)
                horizontalLineTo(18.4f)
                lineToRelative(1.3f, 1.3f)
                arcToRelative(1f, 1f, 0f, true, true, -1.42f, 1.4f)
                lineToRelative(-3f, -3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                lineToRelative(3f, -3f)
                arcToRelative(1f, 1f, 0f, true, true, 1.42f, 1.4f)
                lineTo(18.4f, 26f)
                horizontalLineToRelative(7.09f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.18f, -3.72f)
                lineToRelative(-4.1f, -7.32f)
                close()
                moveTo(13f, 26f)
                horizontalLineTo(6.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.18f, -3.72f)
                lineToRelative(3.87f, -6.93f)
                lineToRelative(0.9f, 2.05f)
                arcToRelative(1f, 1f, 0f, false, false, 1.83f, -0.8f)
                lineToRelative(-1.75f, -4f)
                arcToRelative(1f, 1f, 0f, false, false, -1.15f, -0.57f)
                lineToRelative(-4.25f, 1f)
                arcToRelative(1f, 1f, 0f, true, false, 0.46f, 1.94f)
                lineToRelative(2.17f, -0.5f)
                lineToRelative(-3.83f, 6.83f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 28f)
                horizontalLineTo(13f)
                verticalLineToRelative(-2f)
                close()
            }
        }.build()
        return _Recycle32!!
    }

@Suppress("ObjectPropertyName")
private var _Recycle32: ImageVector? = null
