package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClipboardImage24: ImageVector
    get() {
        if (_ClipboardImage24 != null) {
            return _ClipboardImage24!!
        }
        _ClipboardImage24 = ImageVector.Builder(
            name = "ClipboardImage24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.75f, 3.5f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveTo(10.25f, 2f)
                horizontalLineToRelative(3.5f)
                curveToRelative(1.16f, 0f, 2.11f, 0.87f, 2.24f, 2f)
                horizontalLineToRelative(1.76f)
                curveTo(18.99f, 4f, 20f, 5f, 20f, 6.25f)
                verticalLineTo(11f)
                horizontalLineToRelative(-5f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.73f, 0.2f, 1.41f, 0.54f, 2f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 22f, 4f, 21f, 4f, 19.75f)
                verticalLineTo(6.25f)
                curveTo(4f, 5.01f, 5f, 4f, 6.25f, 4f)
                horizontalLineToRelative(1.76f)
                curveToRelative(0.13f, -1.13f, 1.08f, -2f, 2.24f, -2f)
                close()
                moveTo(15f, 12f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.56f, 0.15f, 1.08f, 0.42f, 1.52f)
                lineToRelative(3.49f, -3.49f)
                curveToRelative(0.88f, -0.88f, 2.3f, -0.88f, 3.18f, 0f)
                lineToRelative(3.5f, 3.5f)
                curveToRelative(0.26f, -0.45f, 0.41f, -0.97f, 0.41f, -1.53f)
                verticalLineToRelative(-5f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(0f, 11f)
                curveToRelative(-0.56f, 0f, -1.08f, -0.15f, -1.52f, -0.42f)
                lineToRelative(3.49f, -3.49f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(3.5f, 3.5f)
                curveToRelative(-0.45f, 0.26f, -0.97f, 0.41f, -1.53f, 0.41f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(5f, -7f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
            }
        }.build()
        return _ClipboardImage24!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardImage24: ImageVector? = null
