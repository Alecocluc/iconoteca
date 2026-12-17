package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageOff48: ImageVector
    get() {
        if (_ImageOff48 != null) {
            return _ImageOff48!!
        }
        _ImageOff48 = ImageVector.Builder(
            name = "ImageOff48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(39.27f, 41.03f)
                lineToRelative(2.6f, 2.6f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, -1.76f)
                lineTo(6.13f, 4.37f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1.76f, 1.76f)
                lineToRelative(2.6f, 2.6f)
                arcTo(5.97f, 5.97f, 0f, false, false, 6f, 12f)
                verticalLineToRelative(24f)
                curveToRelative(0f, 1.2f, 0.35f, 2.33f, 0.97f, 3.27f)
                lineToRelative(14.38f, -14.39f)
                curveToRelative(0.3f, -0.3f, 0.66f, -0.55f, 1.03f, -0.73f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 0f)
                lineTo(8.73f, 41.03f)
                curveToRelative(0.94f, 0.62f, 2.07f, 0.97f, 3.27f, 0.97f)
                horizontalLineToRelative(24f)
                curveToRelative(1.2f, 0f, 2.33f, -0.35f, 3.27f, -0.97f)
                close()
                moveToRelative(2.6f, -3.76f)
                curveToRelative(0.08f, -0.41f, 0.13f, -0.83f, 0.13f, -1.27f)
                verticalLineTo(12f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineTo(12f)
                curveToRelative(-0.44f, 0f, -0.86f, 0.05f, -1.27f, 0.13f)
                lineToRelative(31.14f, 31.14f)
                close()
                moveTo(35.5f, 16.5f)
                arcToRelative(4f, 4f, 0f, true, true, -8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
            }
        }.build()
        return _ImageOff48!!
    }

@Suppress("ObjectPropertyName")
private var _ImageOff48: ImageVector? = null
