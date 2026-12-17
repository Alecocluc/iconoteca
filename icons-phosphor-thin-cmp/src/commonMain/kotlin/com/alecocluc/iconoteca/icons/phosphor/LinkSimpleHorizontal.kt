package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.LinkSimpleHorizontal: ImageVector
    get() {
        if (_LinkSimpleHorizontal != null) {
            return _LinkSimpleHorizontal!!
        }
        _LinkSimpleHorizontal = ImageVector.Builder(
            name = "LinkSimpleHorizontal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 124f)
                horizontalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                close()
                moveToRelative(24f, 48f)
                horizontalLineTo(64f)
                arcToRelative(44f, 44f, 0f, false, true, 0f, -88f)
                horizontalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(64f)
                arcToRelative(52f, 52f, 0f, false, false, 0f, 104f)
                horizontalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(88f, -96f)
                horizontalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(40f)
                arcToRelative(44f, 44f, 0f, false, true, 0f, 88f)
                horizontalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(40f)
                arcToRelative(52f, 52f, 0f, false, false, 0f, -104f)
                close()
            }
        }.build()
        return _LinkSimpleHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _LinkSimpleHorizontal: ImageVector? = null
