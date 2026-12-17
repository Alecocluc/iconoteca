package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClipboardHeart20: ImageVector
    get() {
        if (_ClipboardHeart20 != null) {
            return _ClipboardHeart20!!
        }
        _ClipboardHeart20 = ImageVector.Builder(
            name = "ClipboardHeart20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.09f, 3f)
                curveToRelative(0.2f, -0.58f, 0.76f, -1f, 1.41f, -1f)
                horizontalLineToRelative(3f)
                curveToRelative(0.65f, 0f, 1.2f, 0.42f, 1.41f, 1f)
                horizontalLineToRelative(1.59f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(9f)
                curveToRelative(-0.7f, 0.03f, -1.4f, 0.25f, -2f, 0.66f)
                arcToRelative(3.85f, 3.85f, 0f, false, false, -4.87f, 5.91f)
                lineTo(11.55f, 18f)
                horizontalLineTo(5.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 16.5f)
                verticalLineToRelative(-12f)
                curveTo(4f, 3.67f, 4.67f, 3f, 5.5f, 3f)
                horizontalLineToRelative(1.59f)
                close()
                moveTo(8.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(5.15f, 15.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0f)
                lineToRelative(3.82f, -3.81f)
                arcToRelative(2.85f, 2.85f, 0f, true, false, -4.03f, -4.04f)
                lineToRelative(-0.14f, 0.14f)
                lineToRelative(-0.13f, -0.14f)
                arcToRelative(2.85f, 2.85f, 0f, true, false, -4.04f, 4.04f)
                lineToRelative(3.82f, 3.81f)
                close()
            }
        }.build()
        return _ClipboardHeart20!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardHeart20: ImageVector? = null
