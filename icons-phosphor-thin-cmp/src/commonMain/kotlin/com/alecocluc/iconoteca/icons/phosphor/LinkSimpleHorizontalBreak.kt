package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.LinkSimpleHorizontalBreak: ImageVector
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
                moveTo(20f, 128f)
                arcToRelative(44.05f, 44.05f, 0f, false, false, 44f, 44f)
                horizontalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(64f)
                arcTo(52f, 52f, 0f, false, true, 64f, 76f)
                horizontalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(64f)
                arcTo(44.05f, 44.05f, 0f, false, false, 20f, 128f)
                close()
                moveTo(192f, 76f)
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
        return _LinkSimpleHorizontalBreak!!
    }

@Suppress("ObjectPropertyName")
private var _LinkSimpleHorizontalBreak: ImageVector? = null
