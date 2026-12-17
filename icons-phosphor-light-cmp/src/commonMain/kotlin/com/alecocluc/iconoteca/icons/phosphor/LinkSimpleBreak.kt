package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.LinkSimpleBreak: ImageVector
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
                moveTo(214.2f, 118.18f)
                lineToRelative(-30.07f, 30.07f)
                arcToRelative(6f, 6f, 0f, false, true, -8.49f, -8.49f)
                lineToRelative(30.08f, -30.07f)
                arcToRelative(42f, 42f, 0f, false, false, -59.41f, -59.41f)
                lineTo(116.24f, 80.34f)
                arcToRelative(6f, 6f, 0f, false, true, -8.49f, -8.49f)
                lineToRelative(30.07f, -30f)
                arcToRelative(54f, 54f, 0f, false, true, 76.38f, 76.38f)
                close()
                moveToRelative(-74.44f, 57.46f)
                lineToRelative(-30.07f, 30.08f)
                arcToRelative(42f, 42f, 0f, false, true, -59.41f, -59.41f)
                lineToRelative(30.06f, -30.07f)
                arcToRelative(6f, 6f, 0f, false, false, -8.49f, -8.49f)
                lineToRelative(-30f, 30.07f)
                arcToRelative(54f, 54f, 0f, false, false, 76.38f, 76.39f)
                lineToRelative(30.07f, -30.08f)
                arcToRelative(6f, 6f, 0f, false, false, -8.49f, -8.49f)
                close()
            }
        }.build()
        return _LinkSimpleBreak!!
    }

@Suppress("ObjectPropertyName")
private var _LinkSimpleBreak: ImageVector? = null
