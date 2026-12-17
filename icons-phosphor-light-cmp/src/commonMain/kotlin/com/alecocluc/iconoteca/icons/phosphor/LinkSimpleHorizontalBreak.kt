package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.LinkSimpleHorizontalBreak: ImageVector
    get() {
        if (_LinkSimpleHorizontalBreak != null) {
            return _LinkSimpleHorizontalBreak!!
        }
        _LinkSimpleHorizontalBreak = ImageVector.Builder(
            name = "LinkSimpleHorizontalBreak",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 128f)
                arcToRelative(42f, 42f, 0f, false, false, 42f, 42f)
                horizontalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(64f)
                arcTo(54f, 54f, 0f, false, true, 64f, 74f)
                horizontalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(64f)
                arcTo(42f, 42f, 0f, false, false, 22f, 128f)
                close()
                moveTo(192f, 74f)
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
        return _LinkSimpleHorizontalBreak!!
    }

@Suppress("ObjectPropertyName")
private var _LinkSimpleHorizontalBreak: ImageVector? = null
