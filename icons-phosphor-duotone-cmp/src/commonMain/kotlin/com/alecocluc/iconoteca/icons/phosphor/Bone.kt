package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Bone: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(225.09f, 102.44f)
                arcToRelative(28f, 28f, 0f, false, true, -35.92f, 5.3f)
                arcToRelative(8f, 8f, 0f, false, false, -10f, 1.07f)
                lineToRelative(-70.38f, 70.38f)
                arcToRelative(8f, 8f, 0f, false, false, -1.07f, 10f)
                arcToRelative(28f, 28f, 0f, true, true, -51.42f, 10.51f)
                arcToRelative(28f, 28f, 0f, true, true, 10.51f, -51.42f)
                arcToRelative(8f, 8f, 0f, false, false, 10f, -1.07f)
                lineToRelative(70.38f, -70.38f)
                arcToRelative(8f, 8f, 0f, false, false, 1.07f, -10f)
                arcToRelative(28f, 28f, 0f, true, true, 51.42f, -10.51f)
                arcToRelative(28f, 28f, 0f, false, true, 25.41f, 46.12f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(231.67f, 60.89f)
                arcToRelative(35.82f, 35.82f, 0f, false, false, -23.82f, -12.74f)
                arcToRelative(36f, 36f, 0f, true, false, -66.37f, 22.92f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, 0f, 0.08f)
                lineTo(71.17f, 141.51f)
                reflectiveCurveToRelative(0f, 0f, -0.1f, 0f)
                arcToRelative(36f, 36f, 0f, true, false, -22.92f, 66.37f)
                arcToRelative(36f, 36f, 0f, true, false, 66.37f, -22.92f)
                arcToRelative(0.54f, 0.54f, 0f, false, true, 0f, -0.08f)
                lineToRelative(70.35f, -70.36f)
                reflectiveCurveToRelative(0f, 0f, 0.1f, 0f)
                arcToRelative(36f, 36f, 0f, false, false, 46.74f, -53.63f)
                close()
                moveTo(219.1f, 97.16f)
                arcToRelative(20f, 20f, 0f, false, true, -25.67f, 3.8f)
                arcToRelative(16f, 16f, 0f, false, false, -19.88f, 2.19f)
                lineToRelative(-70.4f, 70.4f)
                arcTo(16f, 16f, 0f, false, false, 101f, 193.43f)
                arcToRelative(20f, 20f, 0f, true, true, -36.75f, 7.5f)
                arcToRelative(8f, 8f, 0f, false, false, -7.91f, -9.24f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, -1.23f, 0.1f)
                arcTo(20f, 20f, 0f, true, true, 62.57f, 155f)
                arcToRelative(16f, 16f, 0f, false, false, 19.88f, -2.19f)
                lineToRelative(70.4f, -70.4f)
                arcTo(16f, 16f, 0f, false, false, 155f, 62.57f)
                arcToRelative(20f, 20f, 0f, true, true, 36.75f, -7.5f)
                arcToRelative(8f, 8f, 0f, false, false, 9.14f, 9.14f)
                arcToRelative(20f, 20f, 0f, false, true, 18.17f, 33f)
                close()
            }
        }.build()
        return _Bone!!
    }

@Suppress("ObjectPropertyName")
private var _Bone: ImageVector? = null
