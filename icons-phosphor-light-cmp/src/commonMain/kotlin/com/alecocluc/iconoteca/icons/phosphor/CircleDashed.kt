package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CircleDashed: ImageVector
    get() {
        if (_CircleDashed != null) {
            return _CircleDashed!!
        }
        _CircleDashed = ImageVector.Builder(
            name = "CircleDashed",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(98.19f, 36.54f)
                arcToRelative(6f, 6f, 0f, false, true, 4.3f, -7.31f)
                arcToRelative(102.12f, 102.12f, 0f, false, true, 51f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, -3f, 11.62f)
                arcToRelative(90f, 90f, 0f, false, false, -45f, 0f)
                arcTo(6f, 6f, 0f, false, true, 98.19f, 36.54f)
                close()
                moveToRelative(-43f, 20f)
                arcTo(102.07f, 102.07f, 0f, false, false, 29.7f, 100.7f)
                arcToRelative(6f, 6f, 0f, false, false, 4.19f, 7.38f)
                arcToRelative(5.88f, 5.88f, 0f, false, false, 1.6f, 0.22f)
                arcToRelative(6f, 6f, 0f, false, false, 5.78f, -4.4f)
                arcTo(90f, 90f, 0f, false, true, 63.78f, 65f)
                arcToRelative(6f, 6f, 0f, true, false, -8.56f, -8.41f)
                close()
                moveTo(41.28f, 152.09f)
                arcToRelative(6f, 6f, 0f, true, false, -11.56f, 3.2f)
                arcToRelative(102f, 102f, 0f, false, false, 25.49f, 44.18f)
                arcToRelative(6f, 6f, 0f, false, false, 8.55f, -8.41f)
                arcTo(90.11f, 90.11f, 0f, false, true, 41.28f, 152.09f)
                close()
                moveToRelative(109.21f, 63.06f)
                arcToRelative(90f, 90f, 0f, false, true, -45f, 0f)
                arcToRelative(6f, 6f, 0f, true, false, -3f, 11.62f)
                arcToRelative(102.16f, 102.16f, 0f, false, false, 51f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, -3f, -11.62f)
                close()
                moveToRelative(71.62f, -67.23f)
                arcToRelative(6f, 6f, 0f, false, false, -7.38f, 4.18f)
                arcToRelative(90f, 90f, 0f, false, true, -22.51f, 39f)
                arcToRelative(6f, 6f, 0f, true, false, 8.56f, 8.41f)
                arcTo(102.12f, 102.12f, 0f, false, false, 226.3f, 155.3f)
                arcTo(6f, 6f, 0f, false, false, 222.11f, 147.92f)
                close()
                moveToRelative(-7.39f, -44f)
                arcToRelative(6f, 6f, 0f, false, false, 5.78f, 4.4f)
                arcToRelative(5.88f, 5.88f, 0f, false, false, 1.6f, -0.22f)
                arcToRelative(6f, 6f, 0f, false, false, 4.18f, -7.38f)
                arcToRelative(102f, 102f, 0f, false, false, -25.49f, -44.18f)
                arcToRelative(6f, 6f, 0f, false, false, -8.55f, 8.41f)
                arcTo(90.05f, 90.05f, 0f, false, true, 214.72f, 103.91f)
                close()
            }
        }.build()
        return _CircleDashed!!
    }

@Suppress("ObjectPropertyName")
private var _CircleDashed: ImageVector? = null
