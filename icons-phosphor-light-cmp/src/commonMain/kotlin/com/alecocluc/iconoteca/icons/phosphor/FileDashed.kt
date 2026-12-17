package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FileDashed: ImageVector
    get() {
        if (_FileDashed != null) {
            return _FileDashed!!
        }
        _FileDashed = ImageVector.Builder(
            name = "FileDashed",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(78f, 224f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(56f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(32f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineTo(72f)
                arcTo(6f, 6f, 0f, false, true, 78f, 224f)
                close()
                moveTo(214f, 88f)
                verticalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(94f)
                horizontalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -6f)
                verticalLineTo(38f)
                horizontalLineTo(120f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(32f)
                arcToRelative(6f, 6f, 0f, false, true, 4.24f, 1.76f)
                lineToRelative(56f, 56f)
                arcTo(6f, 6f, 0f, false, true, 214f, 88f)
                close()
                moveToRelative(-56f, -6f)
                horizontalLineToRelative(35.51f)
                lineTo(158f, 46.49f)
                close()
                moveTo(80f, 26f)
                horizontalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 42f, 40f)
                verticalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(208f, 170f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(40f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-8f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(8f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(176f)
                arcTo(6f, 6f, 0f, false, false, 208f, 170f)
                close()
                moveTo(48f, 150f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(40f)
                arcTo(6f, 6f, 0f, false, false, 48f, 150f)
                close()
                moveToRelative(104f, 68f)
                horizontalLineTo(112f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
            }
        }.build()
        return _FileDashed!!
    }

@Suppress("ObjectPropertyName")
private var _FileDashed: ImageVector? = null
