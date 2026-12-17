package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Notepad: ImageVector
    get() {
        if (_Notepad != null) {
            return _Notepad!!
        }
        _Notepad = ImageVector.Builder(
            name = "Notepad",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(164f, 128f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(64f)
                arcTo(4f, 4f, 0f, false, true, 164f, 128f)
                close()
                moveToRelative(-4f, 28f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(212f, 48f)
                verticalLineTo(200f)
                arcToRelative(28f, 28f, 0f, false, true, -28f, 28f)
                horizontalLineTo(72f)
                arcToRelative(28f, 28f, 0f, false, true, -28f, -28f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, true, 56f, 36f)
                horizontalLineTo(76f)
                verticalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineTo(36f)
                horizontalLineToRelative(40f)
                verticalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineTo(36f)
                horizontalLineToRelative(40f)
                verticalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineTo(36f)
                horizontalLineToRelative(20f)
                arcTo(12f, 12f, 0f, false, true, 212f, 48f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(180f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(44f)
                horizontalLineTo(132f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(44f)
                horizontalLineTo(84f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(44f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(184f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                close()
            }
        }.build()
        return _Notepad!!
    }

@Suppress("ObjectPropertyName")
private var _Notepad: ImageVector? = null
