package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.LinkSimpleHorizontal: ImageVector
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
                moveTo(80f, 122f)
                horizontalLineToRelative(96f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                close()
                moveToRelative(24f, 48f)
                horizontalLineTo(64f)
                arcToRelative(42f, 42f, 0f, false, true, 0f, -84f)
                horizontalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(64f)
                arcToRelative(54f, 54f, 0f, false, false, 0f, 108f)
                horizontalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(88f, -96f)
                horizontalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(40f)
                arcToRelative(42f, 42f, 0f, false, true, 0f, 84f)
                horizontalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(40f)
                arcToRelative(54f, 54f, 0f, false, false, 0f, -108f)
                close()
            }
        }.build()
        return _LinkSimpleHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _LinkSimpleHorizontal: ImageVector? = null
