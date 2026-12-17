package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Cookie: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 128f)
                arcToRelative(96f, 96f, 0f, true, true, -96f, -96f)
                arcToRelative(48f, 48f, 0f, false, false, 48f, 48f)
                arcTo(48f, 48f, 0f, false, false, 224f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(164.49f, 163.51f)
                arcToRelative(12f, 12f, 0f, true, true, -17f, 0f)
                arcTo(12f, 12f, 0f, false, true, 164.49f, 163.51f)
                close()
                moveToRelative(-81f, -8f)
                arcToRelative(12f, 12f, 0f, true, false, 17f, 0f)
                arcTo(12f, 12f, 0f, false, false, 83.51f, 155.51f)
                close()
                moveToRelative(9f, -39f)
                arcToRelative(12f, 12f, 0f, true, false, -17f, 0f)
                arcTo(12f, 12f, 0f, false, false, 92.49f, 116.49f)
                close()
                moveToRelative(48f, -1f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, 17f)
                arcTo(12f, 12f, 0f, false, false, 140.49f, 115.51f)
                close()
                moveTo(232f, 128f)
                arcTo(104f, 104f, 0f, true, true, 128f, 24f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                arcToRelative(40f, 40f, 0f, false, false, 40f, 40f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                arcToRelative(40f, 40f, 0f, false, false, 40f, 40f)
                arcTo(8f, 8f, 0f, false, true, 232f, 128f)
                close()
                moveToRelative(-16.31f, 7.39f)
                arcTo(56.13f, 56.13f, 0f, false, true, 168.5f, 87.5f)
                arcToRelative(56.13f, 56.13f, 0f, false, true, -47.89f, -47.19f)
                arcToRelative(88f, 88f, 0f, true, false, 95.08f, 95.08f)
                close()
            }
        }.build()
        return _Cookie!!
    }

@Suppress("ObjectPropertyName")
private var _Cookie: ImageVector? = null
