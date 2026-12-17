package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ChatsCircle: ImageVector
    get() {
        if (_ChatsCircle != null) {
            return _ChatsCircle!!
        }
        _ChatsCircle = ImageVector.Builder(
            name = "ChatsCircle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(235.6f, 215.24f)
                lineToRelative(-8.09f, -28.32f)
                arcTo(76f, 76f, 0f, false, false, 166.76f, 76.31f)
                arcTo(76f, 76f, 0f, true, false, 28.49f, 138.92f)
                lineTo(20.4f, 167.24f)
                arcTo(10f, 10f, 0f, false, false, 30f, 180f)
                arcToRelative(10.08f, 10.08f, 0f, false, false, 2.8f, -0.4f)
                lineToRelative(28.32f, -8.09f)
                arcToRelative(76f, 76f, 0f, false, false, 28.13f, 8.18f)
                arcToRelative(76f, 76f, 0f, false, false, 105.71f, 39.82f)
                lineToRelative(28.32f, 8.09f)
                arcToRelative(10.08f, 10.08f, 0f, false, false, 2.8f, 0.4f)
                arcToRelative(10f, 10f, 0f, false, false, 9.56f, -12.76f)
                close()
                moveToRelative(-174.07f, -52f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -1.1f, 0.16f)
                lineToRelative(-29.87f, 8.53f)
                horizontalLineToRelative(0f)
                arcToRelative(2f, 2f, 0f, false, true, -2.47f, -2.47f)
                lineToRelative(8.53f, -29.87f)
                arcToRelative(4f, 4f, 0f, false, false, -0.33f, -3f)
                arcToRelative(68f, 68f, 0f, true, true, 27.16f, 27.16f)
                arcTo(4f, 4f, 0f, false, false, 61.53f, 163.22f)
                close()
                moveTo(227.4f, 219.4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 0.51f)
                lineToRelative(-29.87f, -8.53f)
                arcToRelative(4f, 4f, 0f, false, false, -3f, 0.33f)
                arcTo(68f, 68f, 0f, false, true, 98f, 180f)
                arcToRelative(76f, 76f, 0f, false, false, 71.5f, -95.28f)
                arcToRelative(68f, 68f, 0f, false, true, 50.21f, 99.88f)
                arcToRelative(4f, 4f, 0f, false, false, -0.33f, 3f)
                lineToRelative(8.53f, 29.87f)
                arcTo(2f, 2f, 0f, false, true, 227.4f, 219.4f)
                close()
            }
        }.build()
        return _ChatsCircle!!
    }

@Suppress("ObjectPropertyName")
private var _ChatsCircle: ImageVector? = null
