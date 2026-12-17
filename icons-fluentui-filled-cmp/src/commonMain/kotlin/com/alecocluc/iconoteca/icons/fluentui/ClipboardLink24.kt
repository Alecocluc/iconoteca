package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClipboardLink24: ImageVector
    get() {
        if (_ClipboardLink24 != null) {
            return _ClipboardLink24!!
        }
        _ClipboardLink24 = ImageVector.Builder(
            name = "ClipboardLink24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.25f, 2f)
                horizontalLineToRelative(3.5f)
                curveToRelative(1.16f, 0f, 2.11f, 0.87f, 2.24f, 2f)
                horizontalLineToRelative(1.76f)
                curveTo(18.99f, 4f, 20f, 5f, 20f, 6.25f)
                verticalLineTo(14f)
                horizontalLineToRelative(-5f)
                arcToRelative(5f, 5f, 0f, false, false, -4f, 8f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 22f, 4f, 21f, 4f, 19.75f)
                verticalLineTo(6.25f)
                curveTo(4f, 5.01f, 5f, 4f, 6.25f, 4f)
                horizontalLineToRelative(1.76f)
                curveToRelative(0.13f, -1.13f, 1.08f, -2f, 2.24f, -2f)
                close()
                moveToRelative(3.5f, 1.5f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveTo(23f, 19f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineToRelative(-0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(0.16f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -0.16f, 5f)
                horizontalLineToRelative(-0.1f)
                arcTo(0.75f, 0.75f, 0f, false, false, 19f, 23f)
                horizontalLineToRelative(0.2f)
                arcToRelative(4f, 4f, 0f, false, false, 3.8f, -4f)
                close()
                moveToRelative(-7.25f, -3.25f)
                arcTo(0.75f, 0.75f, 0f, false, false, 15f, 15f)
                horizontalLineToRelative(-0.2f)
                arcToRelative(4f, 4f, 0f, false, false, 0.2f, 8f)
                horizontalLineToRelative(0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, -1.5f)
                horizontalLineToRelative(-0.16f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0.16f, -5f)
                horizontalLineToRelative(0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.65f, -0.75f)
                close()
                moveToRelative(3f, 2.5f)
                horizontalLineToRelative(-3.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(3.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, -1.5f)
                close()
            }
        }.build()
        return _ClipboardLink24!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardLink24: ImageVector? = null
