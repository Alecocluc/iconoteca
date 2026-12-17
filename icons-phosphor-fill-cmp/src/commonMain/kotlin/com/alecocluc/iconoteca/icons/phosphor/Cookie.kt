package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Cookie: ImageVector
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
                moveTo(224f, 120f)
                arcToRelative(40f, 40f, 0f, false, true, -40f, -40f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                arcToRelative(40f, 40f, 0f, false, true, -40f, -40f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(8f, 8f, 0f, false, false, 224f, 120f)
                close()
                moveTo(75.51f, 99.51f)
                arcToRelative(12f, 12f, 0f, true, true, 0f, 17f)
                arcTo(12f, 12f, 0f, false, true, 75.51f, 99.51f)
                close()
                moveToRelative(25f, 73f)
                arcToRelative(12f, 12f, 0f, true, true, 0f, -17f)
                arcTo(12f, 12f, 0f, false, true, 100.49f, 172.49f)
                close()
                moveToRelative(23f, -40f)
                arcToRelative(12f, 12f, 0f, true, true, 17f, 0f)
                arcTo(12f, 12f, 0f, false, true, 123.51f, 132.49f)
                close()
                moveToRelative(41f, 48f)
                arcToRelative(12f, 12f, 0f, true, true, 0f, -17f)
                arcTo(12f, 12f, 0f, false, true, 164.49f, 180.49f)
                close()
            }
        }.build()
        return _Cookie!!
    }

@Suppress("ObjectPropertyName")
private var _Cookie: ImageVector? = null
