package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.StackSimple: ImageVector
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
                moveTo(13f, 109.21f)
                lineToRelative(112f, 64f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 0f)
                lineToRelative(112f, -64f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -10.42f)
                lineToRelative(-112f, -64f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 0f)
                lineToRelative(-112f, 64f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 10.42f)
                close()
                moveToRelative(115f, -62.3f)
                lineTo(227.91f, 104f)
                lineTo(128f, 161.09f)
                lineTo(28.09f, 104f)
                close()
                moveTo(245.21f, 141f)
                arcToRelative(6f, 6f, 0f, false, true, -2.23f, 8.19f)
                lineToRelative(-112f, 64f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 0f)
                lineToRelative(-112f, -64f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -10.42f)
                lineToRelative(109f, 62.3f)
                lineToRelative(109f, -62.3f)
                arcTo(6f, 6f, 0f, false, true, 245.21f, 141f)
                close()
            }
        }.build()
        return _StackSimple!!
    }

@Suppress("ObjectPropertyName")
private var _StackSimple: ImageVector? = null
