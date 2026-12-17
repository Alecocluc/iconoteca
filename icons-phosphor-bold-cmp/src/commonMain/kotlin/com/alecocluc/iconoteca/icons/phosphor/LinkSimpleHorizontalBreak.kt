package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.LinkSimpleHorizontalBreak: ImageVector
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
                moveTo(28f, 128f)
                arcToRelative(36f, 36f, 0f, false, false, 36f, 36f)
                horizontalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(64f)
                arcTo(60f, 60f, 0f, false, true, 64f, 68f)
                horizontalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(64f)
                arcTo(36f, 36f, 0f, false, false, 28f, 128f)
                close()
                moveTo(192f, 68f)
                horizontalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(40f)
                arcToRelative(36f, 36f, 0f, false, true, 0f, 72f)
                horizontalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(40f)
                arcToRelative(60f, 60f, 0f, false, false, 0f, -120f)
                close()
            }
        }.build()
        return _LinkSimpleHorizontalBreak!!
    }

@Suppress("ObjectPropertyName")
private var _LinkSimpleHorizontalBreak: ImageVector? = null
