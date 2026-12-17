package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Cookie: ImageVector
    get() {
        if (_Cookie != null) {
            return _Cookie!!
        }
        _Cookie = ImageVector.Builder(
            name = "Cookie",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(161.66f, 166.34f)
                arcToRelative(8f, 8f, 0f, true, true, -11.32f, 0f)
                arcTo(8f, 8f, 0f, false, true, 161.66f, 166.34f)
                close()
                moveToRelative(-75.32f, -8f)
                arcToRelative(8f, 8f, 0f, true, false, 11.32f, 0f)
                arcTo(8f, 8f, 0f, false, false, 86.34f, 158.34f)
                close()
                moveToRelative(3.32f, -56f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 11.32f)
                arcTo(8f, 8f, 0f, false, false, 89.66f, 102.34f)
                close()
                moveToRelative(36.68f, 16f)
                arcToRelative(8f, 8f, 0f, true, false, 11.32f, 0f)
                arcTo(8f, 8f, 0f, false, false, 126.34f, 118.34f)
                close()
                moveTo(228f, 128f)
                arcTo(100f, 100f, 0f, true, true, 128f, 28f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                arcToRelative(44.05f, 44.05f, 0f, false, false, 44f, 44f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                arcToRelative(44.05f, 44.05f, 0f, false, false, 44f, 44f)
                arcTo(4f, 4f, 0f, false, true, 228f, 128f)
                close()
                moveToRelative(-8.08f, 3.84f)
                arcToRelative(52.08f, 52.08f, 0f, false, true, -47.78f, -48f)
                arcToRelative(52.08f, 52.08f, 0f, false, true, -48f, -47.78f)
                arcToRelative(92f, 92f, 0f, true, false, 95.76f, 95.76f)
                close()
            }
        }.build()
        return _Cookie!!
    }

@Suppress("ObjectPropertyName")
private var _Cookie: ImageVector? = null
