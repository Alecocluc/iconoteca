package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.StackSimple: ImageVector
    get() {
        if (_StackSimple != null) {
            return _StackSimple!!
        }
        _StackSimple = ImageVector.Builder(
            name = "StackSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 107.47f)
                lineToRelative(112f, 64f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 0f)
                lineToRelative(112f, -64f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -6.94f)
                lineToRelative(-112f, -64f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 0f)
                lineToRelative(-112f, 64f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 6.94f)
                close()
                moveTo(128f, 44.61f)
                lineTo(231.94f, 104f)
                lineTo(128f, 163.39f)
                lineTo(24.06f, 104f)
                close()
                moveTo(243.47f, 142f)
                arcToRelative(4f, 4f, 0f, false, true, -1.49f, 5.45f)
                lineToRelative(-112f, 64f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 0f)
                lineToRelative(-112f, -64f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -6.94f)
                lineToRelative(110f, 62.86f)
                lineToRelative(110f, -62.86f)
                arcTo(4f, 4f, 0f, false, true, 243.47f, 142f)
                close()
            }
        }.build()
        return _StackSimple!!
    }

@Suppress("ObjectPropertyName")
private var _StackSimple: ImageVector? = null
