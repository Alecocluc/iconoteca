package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CursorText: ImageVector
    get() {
        if (_CursorText != null) {
            return _CursorText!!
        }
        _CursorText = ImageVector.Builder(
            name = "CursorText",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(182f, 208f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(160f)
                arcToRelative(38f, 38f, 0f, false, true, -32f, -17.55f)
                arcTo(38f, 38f, 0f, false, true, 96f, 214f)
                horizontalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(96f)
                arcToRelative(26f, 26f, 0f, false, false, 26f, -26f)
                verticalLineTo(134f)
                horizontalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(18f)
                verticalLineTo(80f)
                arcTo(26f, 26f, 0f, false, false, 96f, 54f)
                horizontalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(96f)
                arcToRelative(38f, 38f, 0f, false, true, 32f, 17.55f)
                arcTo(38f, 38f, 0f, false, true, 160f, 42f)
                horizontalLineToRelative(16f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(160f)
                arcToRelative(26f, 26f, 0f, false, false, -26f, 26f)
                verticalLineToRelative(42f)
                horizontalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(134f)
                verticalLineToRelative(42f)
                arcToRelative(26f, 26f, 0f, false, false, 26f, 26f)
                horizontalLineToRelative(16f)
                arcTo(6f, 6f, 0f, false, true, 182f, 208f)
                close()
            }
        }.build()
        return _CursorText!!
    }

@Suppress("ObjectPropertyName")
private var _CursorText: ImageVector? = null
