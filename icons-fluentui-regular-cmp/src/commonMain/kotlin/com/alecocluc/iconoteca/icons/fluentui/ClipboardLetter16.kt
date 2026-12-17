package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClipboardLetter16: ImageVector
    get() {
        if (_ClipboardLetter16 != null) {
            return _ClipboardLetter16!!
        }
        _ClipboardLetter16 = ImageVector.Builder(
            name = "ClipboardLetter16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.09f, 2f)
                curveToRelative(0.2f, -0.58f, 0.76f, -1f, 1.41f, -1f)
                horizontalLineToRelative(3f)
                curveToRelative(0.65f, 0f, 1.2f, 0.42f, 1.41f, 1f)
                horizontalLineToRelative(0.59f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(3.72f)
                lineToRelative(-0.13f, -0.3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.87f, -0.83f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-0.59f)
                curveToRelative(-0.2f, 0.58f, -0.76f, 1f, -1.41f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.41f, -1f)
                horizontalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2.58f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 13.5f)
                verticalLineToRelative(-10f)
                curveTo(3f, 2.67f, 3.67f, 2f, 4.5f, 2f)
                horizontalLineToRelative(0.59f)
                close()
                moveTo(6.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(5.45f, 5.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.92f, 0f)
                lineToRelative(-2.11f, 4.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.05f, 0.1f)
                lineToRelative(-0.83f, 1.96f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.92f, 0.4f)
                lineTo(9.68f, 13f)
                horizontalLineToRelative(3.63f)
                lineToRelative(0.73f, 1.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.91f, -0.4f)
                lineToRelative(-0.83f, -1.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.05f, -0.1f)
                lineTo(11.95f, 7.3f)
                close()
                moveToRelative(0.93f, 4.7f)
                horizontalLineTo(10.1f)
                lineToRelative(1.38f, -3.23f)
                lineTo(12.88f, 12f)
                close()
            }
        }.build()
        return _ClipboardLetter16!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardLetter16: ImageVector? = null
