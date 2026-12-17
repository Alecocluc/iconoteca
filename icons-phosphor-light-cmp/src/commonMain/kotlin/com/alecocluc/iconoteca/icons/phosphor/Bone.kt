package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Bone: ImageVector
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
                moveTo(230.14f, 62.17f)
                arcTo(33.88f, 33.88f, 0f, false, false, 206f, 50f)
                arcToRelative(34f, 34f, 0f, true, false, -62.81f, 20f)
                arcToRelative(2f, 2f, 0f, false, true, -0.23f, 2.54f)
                lineTo(72.56f, 143f)
                arcToRelative(2.06f, 2.06f, 0f, false, true, -2.55f, 0.23f)
                arcTo(34f, 34f, 0f, true, false, 50f, 206f)
                arcToRelative(34f, 34f, 0f, true, false, 62.81f, -20f)
                arcToRelative(2f, 2f, 0f, false, true, 0.23f, -2.54f)
                lineToRelative(70.4f, -70.4f)
                arcToRelative(2f, 2f, 0f, false, true, 2.54f, -0.23f)
                arcToRelative(34f, 34f, 0f, false, false, 44.15f, -50.65f)
                close()
                moveTo(220.6f, 98.48f)
                arcToRelative(22f, 22f, 0f, false, true, -28.24f, 4.17f)
                arcToRelative(14f, 14f, 0f, false, false, -17.4f, 1.92f)
                lineTo(104.57f, 175f)
                arcToRelative(14f, 14f, 0f, false, false, -1.92f, 17.4f)
                arcToRelative(22f, 22f, 0f, true, true, -40.41f, 8.26f)
                arcToRelative(6f, 6f, 0f, false, false, -5.93f, -6.93f)
                arcToRelative(7.28f, 7.28f, 0f, false, false, -0.93f, 0.07f)
                arcToRelative(22f, 22f, 0f, true, true, 8.26f, -40.41f)
                arcTo(14f, 14f, 0f, false, false, 81f, 151.43f)
                lineTo(151.43f, 81f)
                arcToRelative(14f, 14f, 0f, false, false, 1.92f, -17.4f)
                arcToRelative(22f, 22f, 0f, true, true, 40.41f, -8.26f)
                arcToRelative(6f, 6f, 0f, false, false, 6.86f, 6.86f)
                arcToRelative(22f, 22f, 0f, false, true, 20f, 36.24f)
                close()
            }
        }.build()
        return _Bone!!
    }

@Suppress("ObjectPropertyName")
private var _Bone: ImageVector? = null
