package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClipboardTextLtr24: ImageVector
    get() {
        if (_ClipboardTextLtr24 != null) {
            return _ClipboardTextLtr24!!
        }
        _ClipboardTextLtr24 = ImageVector.Builder(
            name = "ClipboardTextLtr24",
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
                moveToRelative(0f, -1.5f)
                curveToRelative(1.14f, 0f, 2.08f, 0.85f, 2.23f, 1.94f)
                lineToRelative(0.01f, 0.14f)
                verticalLineTo(4f)
                horizontalLineToRelative(1.76f)
                curveTo(18.99f, 4f, 20f, 5f, 20f, 6.25f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 22f, 4f, 21f, 4f, 19.75f)
                verticalLineTo(6.25f)
                curveTo(4f, 5.01f, 5f, 4f, 6.25f, 4f)
                horizontalLineToRelative(1.76f)
                verticalLineToRelative(0.08f)
                lineToRelative(0.01f, -0.14f)
                arcTo(2.25f, 2.25f, 0f, false, true, 10.25f, 2f)
                horizontalLineToRelative(3.5f)
                close()
                moveTo(14f, 17f)
                horizontalLineTo(8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveToRelative(-2f, -4f)
                horizontalLineTo(8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveToRelative(4f, -4f)
                horizontalLineTo(8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(8f)
                arcTo(0.75f, 0.75f, 0f, false, false, 16f, 9f)
                close()
            }
        }.build()
        return _ClipboardTextLtr24!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardTextLtr24: ImageVector? = null
