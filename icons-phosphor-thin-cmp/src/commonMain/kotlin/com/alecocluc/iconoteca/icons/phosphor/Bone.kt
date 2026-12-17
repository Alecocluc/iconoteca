package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Bone: ImageVector
    get() {
        if (_Bone != null) {
            return _Bone!!
        }
        _Bone = ImageVector.Builder(
            name = "Bone",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228.6f, 63.46f)
                arcTo(31.83f, 31.83f, 0f, false, false, 204.1f, 52f)
                horizontalLineTo(204f)
                arcToRelative(32f, 32f, 0f, true, false, -59.17f, 17f)
                arcToRelative(4f, 4f, 0f, false, true, -0.51f, 5f)
                lineTo(74f, 144.36f)
                arcToRelative(4f, 4f, 0f, false, true, -5f, 0.51f)
                arcTo(32f, 32f, 0f, true, false, 51.9f, 204f)
                horizontalLineTo(52f)
                arcToRelative(32f, 32f, 0f, true, false, 59.16f, -17f)
                arcToRelative(4f, 4f, 0f, false, true, 0.51f, -5f)
                lineTo(182f, 111.64f)
                arcToRelative(4f, 4f, 0f, false, true, 5f, -0.51f)
                arcTo(32f, 32f, 0f, false, false, 228.6f, 63.46f)
                close()
                moveTo(222.1f, 99.8f)
                arcToRelative(24f, 24f, 0f, false, true, -30.8f, 4.55f)
                arcTo(12f, 12f, 0f, false, false, 176.37f, 106f)
                lineTo(106f, 176.37f)
                arcToRelative(12f, 12f, 0f, false, false, -1.63f, 14.93f)
                arcToRelative(24f, 24f, 0f, true, true, -44.09f, 9f)
                arcToRelative(4f, 4f, 0f, false, false, -1.12f, -3.45f)
                arcToRelative(4f, 4f, 0f, false, false, -2.83f, -1.17f)
                arcToRelative(4.32f, 4.32f, 0f, false, false, -0.62f, 0.05f)
                arcToRelative(24f, 24f, 0f, true, true, 9f, -44.09f)
                arcTo(12f, 12f, 0f, false, false, 79.63f, 150f)
                lineTo(150f, 79.63f)
                arcToRelative(12f, 12f, 0f, false, false, 1.63f, -14.93f)
                arcToRelative(24f, 24f, 0f, true, true, 44.09f, -9f)
                arcToRelative(4f, 4f, 0f, false, false, 4.57f, 4.57f)
                arcTo(24f, 24f, 0f, false, true, 222.1f, 99.8f)
                close()
            }
        }.build()
        return _Bone!!
    }

@Suppress("ObjectPropertyName")
private var _Bone: ImageVector? = null
