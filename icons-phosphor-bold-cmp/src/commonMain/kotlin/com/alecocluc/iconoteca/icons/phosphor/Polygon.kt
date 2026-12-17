package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Polygon: ImageVector
    get() {
        if (_Polygon != null) {
            return _Polygon!!
        }
        _Polygon = ImageVector.Builder(
            name = "Polygon",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(233.47f, 97.45f)
                arcToRelative(36f, 36f, 0f, false, false, -50.92f, -50.92f)
                horizontalLineToRelative(0f)
                arcToRelative(36.18f, 36.18f, 0f, false, false, -4.12f, 4.95f)
                lineToRelative(-22.55f, -6.15f)
                arcToRelative(36f, 36f, 0f, false, false, -61.34f, -22.8f)
                horizontalLineToRelative(0f)
                arcToRelative(36.05f, 36.05f, 0f, false, false, -7.8f, 39.24f)
                lineTo(57.19f, 88.37f)
                arcToRelative(36.08f, 36.08f, 0f, false, false, -42.66f, 6.17f)
                horizontalLineToRelative(0f)
                arcToRelative(36f, 36f, 0f, false, false, 45.73f, 55.21f)
                lineToRelative(65.28f, 47.87f)
                arcTo(36f, 36f, 0f, true, false, 182.62f, 180f)
                lineTo(208f, 108f)
                arcTo(35.91f, 35.91f, 0f, false, false, 233.47f, 97.45f)
                close()
                moveToRelative(-93.74f, 80.81f)
                lineTo(74.45f, 130.39f)
                arcToRelative(36.19f, 36.19f, 0f, false, false, -1.21f, -24.17f)
                lineTo(102.8f, 79.61f)
                arcToRelative(36f, 36f, 0f, false, false, 42.66f, -6.16f)
                arcToRelative(35.47f, 35.47f, 0f, false, false, 4.12f, -5f)
                lineToRelative(22.55f, 6.15f)
                arcToRelative(35.86f, 35.86f, 0f, false, false, 10.42f, 22.8f)
                arcTo(38.06f, 38.06f, 0f, false, false, 185.4f, 100f)
                lineTo(160f, 172f)
                arcTo(36f, 36f, 0f, false, false, 139.73f, 178.26f)
                close()
                moveTo(216.5f, 63.5f)
                arcToRelative(12f, 12f, 0f, true, true, -17f, 0f)
                arcTo(12f, 12f, 0f, false, true, 216.5f, 63.5f)
                close()
                moveToRelative(-105f, -24f)
                arcToRelative(12f, 12f, 0f, true, true, 0f, 17f)
                arcTo(12f, 12f, 0f, false, true, 111.51f, 39.5f)
                close()
                moveToRelative(-80f, 89f)
                arcToRelative(12f, 12f, 0f, true, true, 17f, 0f)
                arcTo(12f, 12f, 0f, false, true, 31.5f, 128.49f)
                close()
                moveToRelative(137f, 88f)
                arcToRelative(12f, 12f, 0f, true, true, 0f, -17f)
                arcTo(12f, 12f, 0f, false, true, 168.49f, 216.5f)
                close()
            }
        }.build()
        return _Polygon!!
    }

@Suppress("ObjectPropertyName")
private var _Polygon: ImageVector? = null
