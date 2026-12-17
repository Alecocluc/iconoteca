package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ImageOff28: ImageVector
    get() {
        if (_ImageOff28 != null) {
            return _ImageOff28!!
        }
        _ImageOff28 = ImageVector.Builder(
            name = "ImageOff28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(1.4f, 1.4f)
                curveToRelative(-0.4f, 0.6f, -0.62f, 1.3f, -0.62f, 2.07f)
                verticalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 6.75f, 25f)
                horizontalLineToRelative(14.5f)
                curveToRelative(0.76f, 0f, 1.48f, -0.23f, 2.07f, -0.62f)
                lineToRelative(1.4f, 1.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveToRelative(9.85f, 11.97f)
                arcToRelative(2f, 2f, 0f, false, false, -0.53f, 0.38f)
                lineToRelative(-7.86f, 7.68f)
                curveToRelative(-0.15f, -0.3f, -0.24f, -0.64f, -0.24f, -1f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -0.35f, 0.08f, -0.68f, 0.22f, -0.97f)
                lineToRelative(8.41f, 8.41f)
                close()
                moveTo(6.22f, 3.04f)
                lineTo(7.68f, 4.5f)
                horizontalLineToRelative(13.57f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(13.57f)
                lineToRelative(1.46f, 1.46f)
                curveToRelative(0.03f, -0.17f, 0.04f, -0.35f, 0.04f, -0.53f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 21.25f, 3f)
                horizontalLineTo(6.75f)
                curveToRelative(-0.18f, 0f, -0.36f, 0.01f, -0.53f, 0.04f)
                close()
                moveTo(22.18f, 23.3f)
                curveToRelative(-0.28f, 0.13f, -0.6f, 0.2f, -0.93f, 0.2f)
                horizontalLineTo(6.75f)
                curveToRelative(-0.33f, 0f, -0.65f, -0.07f, -0.93f, -0.2f)
                lineToRelative(7.83f, -7.66f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0f)
                lineToRelative(7.83f, 7.66f)
                close()
                moveTo(18.5f, 11f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                close()
            }
        }.build()
        return _ImageOff28!!
    }

@Suppress("ObjectPropertyName")
private var _ImageOff28: ImageVector? = null
