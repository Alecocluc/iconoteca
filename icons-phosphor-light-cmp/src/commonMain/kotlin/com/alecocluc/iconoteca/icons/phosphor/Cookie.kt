package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Cookie: ImageVector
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
                moveTo(163.07f, 164.93f)
                arcToRelative(10f, 10f, 0f, true, true, -14.14f, 0f)
                arcTo(10f, 10f, 0f, false, true, 163.07f, 164.93f)
                close()
                moveToRelative(-78.14f, -8f)
                arcToRelative(10f, 10f, 0f, true, false, 14.14f, 0f)
                arcTo(10f, 10f, 0f, false, false, 84.93f, 156.93f)
                close()
                moveToRelative(6.14f, -41.86f)
                arcToRelative(10f, 10f, 0f, true, false, -14.14f, 0f)
                arcTo(10f, 10f, 0f, false, false, 91.07f, 115.07f)
                close()
                moveToRelative(33.86f, 1.86f)
                arcToRelative(10f, 10f, 0f, true, false, 14.14f, 0f)
                arcTo(10f, 10f, 0f, false, false, 124.93f, 116.93f)
                close()
                moveTo(230f, 128f)
                arcTo(102f, 102f, 0f, true, true, 128f, 26f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, 6f)
                arcToRelative(42f, 42f, 0f, false, false, 42f, 42f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, 6f)
                arcToRelative(42f, 42f, 0f, false, false, 42f, 42f)
                arcTo(6f, 6f, 0f, false, true, 230f, 128f)
                close()
                moveToRelative(-12.18f, 5.65f)
                arcTo(54.09f, 54.09f, 0f, false, true, 170.3f, 85.7f)
                arcToRelative(54.09f, 54.09f, 0f, false, true, -48f, -47.53f)
                arcToRelative(90f, 90f, 0f, true, false, 95.47f, 95.48f)
                close()
            }
        }.build()
        return _Cookie!!
    }

@Suppress("ObjectPropertyName")
private var _Cookie: ImageVector? = null
