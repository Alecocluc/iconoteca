package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.LinkSimpleBreak: ImageVector
    get() {
        if (_LinkSimpleBreak != null) {
            return _LinkSimpleBreak!!
        }
        _LinkSimpleBreak = ImageVector.Builder(
            name = "LinkSimpleBreak",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212.79f, 116.77f)
                lineToRelative(-30.07f, 30.06f)
                arcToRelative(4f, 4f, 0f, true, true, -5.66f, -5.66f)
                lineToRelative(30.07f, -30.06f)
                arcToRelative(44f, 44f, 0f, false, false, -62.24f, -62.24f)
                lineTo(114.82f, 78.93f)
                arcToRelative(4f, 4f, 0f, false, true, -5.65f, -5.66f)
                lineToRelative(30.06f, -30.06f)
                arcToRelative(52f, 52f, 0f, false, true, 73.56f, 73.56f)
                close()
                moveToRelative(-71.62f, 60.29f)
                lineToRelative(-30.06f, 30.07f)
                arcToRelative(44f, 44f, 0f, false, true, -62.24f, -62.24f)
                lineToRelative(30.06f, -30.06f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, -5.66f)
                lineTo(43.21f, 139.23f)
                arcToRelative(52f, 52f, 0f, false, false, 73.56f, 73.56f)
                lineToRelative(30.06f, -30.07f)
                arcToRelative(4f, 4f, 0f, true, false, -5.66f, -5.66f)
                close()
            }
        }.build()
        return _LinkSimpleBreak!!
    }

@Suppress("ObjectPropertyName")
private var _LinkSimpleBreak: ImageVector? = null
