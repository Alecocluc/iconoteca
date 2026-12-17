package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Broadcast: ImageVector
    get() {
        if (_Broadcast != null) {
            return _Broadcast!!
        }
        _Broadcast = ImageVector.Builder(
            name = "Broadcast",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(160f, 128f)
                arcToRelative(32f, 32f, 0f, true, true, -32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 160f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 88f)
                arcToRelative(40f, 40f, 0f, true, false, 40f, 40f)
                arcTo(40f, 40f, 0f, false, false, 128f, 88f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 128f, 152f)
                close()
                moveToRelative(73.71f, 7.14f)
                arcToRelative(80f, 80f, 0f, false, true, -14.08f, 22.2f)
                arcToRelative(8f, 8f, 0f, false, true, -11.92f, -10.67f)
                arcToRelative(63.95f, 63.95f, 0f, false, false, 0f, -85.33f)
                arcToRelative(8f, 8f, 0f, true, true, 11.92f, -10.67f)
                arcToRelative(80.08f, 80.08f, 0f, false, true, 14.08f, 84.47f)
                close()
                moveTo(69f, 103.09f)
                arcToRelative(64f, 64f, 0f, false, false, 11.26f, 67.58f)
                arcToRelative(8f, 8f, 0f, false, true, -11.92f, 10.67f)
                arcToRelative(79.93f, 79.93f, 0f, false, true, 0f, -106.67f)
                arcTo(8f, 8f, 0f, true, true, 80.29f, 85.34f)
                arcTo(63.77f, 63.77f, 0f, false, false, 69f, 103.09f)
                close()
                moveTo(248f, 128f)
                arcToRelative(119.58f, 119.58f, 0f, false, true, -34.29f, 84f)
                arcToRelative(8f, 8f, 0f, true, true, -11.42f, -11.2f)
                arcToRelative(103.9f, 103.9f, 0f, false, false, 0f, -145.56f)
                arcTo(8f, 8f, 0f, true, true, 213.71f, 44f)
                arcTo(119.58f, 119.58f, 0f, false, true, 248f, 128f)
                close()
                moveTo(53.71f, 200.78f)
                arcTo(8f, 8f, 0f, true, true, 42.29f, 212f)
                arcToRelative(119.87f, 119.87f, 0f, false, true, 0f, -168f)
                arcToRelative(8f, 8f, 0f, true, true, 11.42f, 11.2f)
                arcToRelative(103.9f, 103.9f, 0f, false, false, 0f, 145.56f)
                close()
            }
        }.build()
        return _Broadcast!!
    }

@Suppress("ObjectPropertyName")
private var _Broadcast: ImageVector? = null
