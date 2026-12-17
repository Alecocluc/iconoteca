package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.LinkSimple: ImageVector
    get() {
        if (_LinkSimple != null) {
            return _LinkSimple!!
        }
        _LinkSimple = ImageVector.Builder(
            name = "LinkSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(164.25f, 91.75f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 8.49f)
                lineToRelative(-64f, 64f)
                arcToRelative(6f, 6f, 0f, false, true, -8.49f, -8.48f)
                lineToRelative(64f, -64f)
                arcTo(6f, 6f, 0f, false, true, 164.25f, 91.75f)
                close()
                moveTo(214.2f, 41.8f)
                arcToRelative(54.07f, 54.07f, 0f, false, false, -76.38f, 0f)
                lineTo(107.75f, 71.85f)
                arcToRelative(6f, 6f, 0f, false, false, 8.49f, 8.49f)
                lineToRelative(30.07f, -30.06f)
                arcToRelative(42f, 42f, 0f, false, true, 59.41f, 59.41f)
                lineToRelative(-30.08f, 30.07f)
                arcToRelative(6f, 6f, 0f, true, false, 8.49f, 8.49f)
                lineToRelative(30.07f, -30.07f)
                arcTo(54f, 54f, 0f, false, false, 214.2f, 41.8f)
                close()
                moveTo(139.76f, 175.64f)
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
        return _LinkSimple!!
    }

@Suppress("ObjectPropertyName")
private var _LinkSimple: ImageVector? = null
