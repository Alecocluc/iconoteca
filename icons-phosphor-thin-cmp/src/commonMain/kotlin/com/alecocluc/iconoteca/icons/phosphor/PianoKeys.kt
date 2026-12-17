package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PianoKeys: ImageVector
    get() {
        if (_PianoKeys != null) {
            return _PianoKeys!!
        }
        _PianoKeys = ImageVector.Builder(
            name = "PianoKeys",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 36f)
                horizontalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 36f, 48f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 208f, 36f)
                close()
                moveTo(76f, 44f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(96f)
                horizontalLineTo(76f)
                close()
                moveToRelative(36f, 104f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(44f)
                horizontalLineToRelative(24f)
                verticalLineTo(144f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(64f)
                horizontalLineTo(100f)
                verticalLineTo(148f)
                close()
                moveToRelative(36f, -8f)
                verticalLineTo(44f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(96f)
                close()
                moveTo(44f, 208f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(68f)
                verticalLineTo(144f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(92f)
                verticalLineToRelative(64f)
                horizontalLineTo(48f)
                arcTo(4f, 4f, 0f, false, true, 44f, 208f)
                close()
                moveToRelative(168f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(164f)
                verticalLineTo(148f)
                horizontalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(44f)
                horizontalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
            }
        }.build()
        return _PianoKeys!!
    }

@Suppress("ObjectPropertyName")
private var _PianoKeys: ImageVector? = null
