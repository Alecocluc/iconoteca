package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageOff28: ImageVector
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
                curveToRelative(0f, 0.76f, 0.23f, 1.48f, 0.62f, 2.07f)
                lineToRelative(8.97f, -8.97f)
                arcToRelative(2f, 2f, 0f, false, true, 0.4f, -0.3f)
                lineToRelative(1.35f, 1.36f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-8.96f, 8.97f)
                curveToRelative(0.6f, 0.4f, 1.3f, 0.62f, 2.07f, 0.62f)
                horizontalLineToRelative(14.5f)
                curveToRelative(0.76f, 0f, 1.48f, -0.23f, 2.07f, -0.62f)
                lineToRelative(1.4f, 1.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveToRelative(2.94f, 0.82f)
                lineToRelative(18.74f, 18.74f)
                curveToRelative(0.03f, -0.17f, 0.04f, -0.35f, 0.04f, -0.53f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 21.25f, 3f)
                horizontalLineTo(6.75f)
                curveToRelative(-0.18f, 0f, -0.36f, 0.01f, -0.53f, 0.04f)
                close()
                moveTo(21.75f, 9f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, -4.5f, 0f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 4.5f, 0f)
                close()
            }
        }.build()
        return _ImageOff28!!
    }

@Suppress("ObjectPropertyName")
private var _ImageOff28: ImageVector? = null
