package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClipboardLetter20: ImageVector
    get() {
        if (_ClipboardLetter20 != null) {
            return _ClipboardLetter20!!
        }
        _ClipboardLetter20 = ImageVector.Builder(
            name = "ClipboardLetter20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 2f)
                curveToRelative(-0.65f, 0f, -1.2f, 0.42f, -1.41f, 1f)
                horizontalLineTo(5.5f)
                curveTo(4.67f, 3f, 4f, 3.67f, 4f, 4.5f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(3.59f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0.04f, -1.1f)
                lineToRelative(3.5f, -8f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.74f, 0f)
                lineToRelative(0.63f, 1.44f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-1.59f)
                curveToRelative(-0.2f, -0.58f, -0.76f, -1f, -1.41f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(3f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(2.95f, 6.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.91f, 0f)
                lineToRelative(-3.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.92f, 0.4f)
                lineToRelative(1.18f, -2.7f)
                horizontalLineToRelative(3.72f)
                lineToRelative(1.18f, 2.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.92f, -0.4f)
                lineToRelative(-3.5f, -8f)
                close()
                moveToRelative(0.97f, 4.7f)
                horizontalLineToRelative(-2.84f)
                lineTo(14f, 10.75f)
                lineTo(15.42f, 14f)
                close()
            }
        }.build()
        return _ClipboardLetter20!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardLetter20: ImageVector? = null
