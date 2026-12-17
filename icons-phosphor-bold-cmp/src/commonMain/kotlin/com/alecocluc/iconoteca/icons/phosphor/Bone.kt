package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Bone: ImageVector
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
                moveTo(234.74f, 58.31f)
                arcToRelative(39.89f, 39.89f, 0f, false, false, -23.35f, -13.7f)
                arcToRelative(40f, 40f, 0f, true, false, -74.86f, 25.87f)
                lineToRelative(-66f, 66.05f)
                arcToRelative(40f, 40f, 0f, true, false, -25.87f, 74.86f)
                arcToRelative(40f, 40f, 0f, true, false, 74.86f, -25.86f)
                lineToRelative(66.05f, -66.06f)
                arcToRelative(40f, 40f, 0f, false, false, 49.22f, -61.16f)
                close()
                moveTo(216.1f, 94.51f)
                arcToRelative(16f, 16f, 0f, false, true, -20.54f, 3f)
                arcToRelative(20f, 20f, 0f, false, false, -24.84f, 2.76f)
                lineToRelative(-70.4f, 70.4f)
                arcToRelative(20f, 20f, 0f, false, false, -2.75f, 24.84f)
                arcToRelative(16f, 16f, 0f, true, true, -29.41f, 6f)
                arcTo(12f, 12f, 0f, false, false, 56.3f, 187.7f)
                arcToRelative(11.61f, 11.61f, 0f, false, false, -1.85f, 0.14f)
                arcToRelative(16f, 16f, 0f, true, true, 6f, -29.4f)
                arcToRelative(20f, 20f, 0f, false, false, 24.83f, -2.76f)
                lineToRelative(70.4f, -70.4f)
                arcToRelative(20f, 20f, 0f, false, false, 2.76f, -24.84f)
                arcToRelative(16f, 16f, 0f, true, true, 29.4f, -6f)
                arcToRelative(12f, 12f, 0f, false, false, 13.71f, 13.71f)
                arcTo(16f, 16f, 0f, false, true, 216.1f, 94.51f)
                close()
            }
        }.build()
        return _Bone!!
    }

@Suppress("ObjectPropertyName")
private var _Bone: ImageVector? = null
