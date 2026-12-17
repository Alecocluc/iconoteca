package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PencilCircle: ImageVector
    get() {
        if (_PencilCircle != null) {
            return _PencilCircle!!
        }
        _PencilCircle = ImageVector.Builder(
            name = "PencilCircle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200.12f, 55.87f)
                arcTo(102f, 102f, 0f, true, false, 55.88f, 200.12f)
                arcTo(102f, 102f, 0f, true, false, 200.12f, 55.87f)
                close()
                moveTo(106f, 134f)
                horizontalLineToRelative(44f)
                lineToRelative(14.1f, 30.56f)
                arcTo(30f, 30f, 0f, false, false, 128f, 174f)
                arcToRelative(30f, 30f, 0f, false, false, -36.11f, -9.46f)
                close()
                moveToRelative(5.54f, -12f)
                lineTo(128f, 86.32f)
                lineTo(144.47f, 122f)
                close()
                moveTo(134f, 192f)
                arcToRelative(18f, 18f, 0f, false, true, 36f, 0f)
                verticalLineToRelative(15.64f)
                arcToRelative(89.26f, 89.26f, 0f, false, true, -36f, 10.14f)
                close()
                moveToRelative(-48f, 0f)
                arcToRelative(18f, 18f, 0f, false, true, 36f, 0f)
                verticalLineToRelative(25.78f)
                arcToRelative(89.26f, 89.26f, 0f, false, true, -36f, -10.14f)
                close()
                moveToRelative(105.64f, -0.36f)
                arcTo(92.76f, 92.76f, 0f, false, true, 182f, 200f)
                verticalLineTo(176f)
                arcToRelative(6f, 6f, 0f, false, false, -0.55f, -2.51f)
                lineToRelative(-48f, -104f)
                arcToRelative(6f, 6f, 0f, false, false, -10.9f, 0f)
                lineToRelative(-48f, 104f)
                arcTo(6f, 6f, 0f, false, false, 74f, 176f)
                verticalLineToRelative(24f)
                arcToRelative(92.76f, 92.76f, 0f, false, true, -9.64f, -8.37f)
                arcToRelative(90f, 90f, 0f, true, true, 127.28f, 0f)
                close()
            }
        }.build()
        return _PencilCircle!!
    }

@Suppress("ObjectPropertyName")
private var _PencilCircle: ImageVector? = null
