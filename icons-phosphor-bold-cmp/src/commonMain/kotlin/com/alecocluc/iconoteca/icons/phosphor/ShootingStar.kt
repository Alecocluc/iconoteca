package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ShootingStar: ImageVector
    get() {
        if (_ShootingStar != null) {
            return _ShootingStar!!
        }
        _ShootingStar = ImageVector.Builder(
            name = "ShootingStar",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(243.18f, 68.87f)
                arcTo(17.16f, 17.16f, 0f, false, false, 228.24f, 57f)
                lineToRelative(-34.83f, -3f)
                lineTo(179.83f, 22.41f)
                arcToRelative(17.24f, 17.24f, 0f, false, false, -31.66f, 0f)
                lineTo(134.6f, 54.07f)
                lineTo(99.76f, 57f)
                arcTo(17.13f, 17.13f, 0f, false, false, 90f, 87.11f)
                lineToRelative(26.3f, 22.46f)
                lineToRelative(-7.87f, 33.36f)
                arcTo(17.2f, 17.2f, 0f, false, false, 134f, 161.56f)
                lineToRelative(30f, -17.82f)
                lineToRelative(30f, 17.82f)
                arcToRelative(17.19f, 17.19f, 0f, false, false, 25.58f, -18.63f)
                lineToRelative(-7.87f, -33.36f)
                lineTo(238f, 87.11f)
                arcTo(17.07f, 17.07f, 0f, false, false, 243.18f, 68.87f)
                close()
                moveTo(192.91f, 94f)
                arcTo(17.05f, 17.05f, 0f, false, false, 187.36f, 111f)
                lineToRelative(5.14f, 21.79f)
                lineToRelative(-19.68f, -11.69f)
                arcToRelative(17.22f, 17.22f, 0f, false, false, -17.64f, 0f)
                lineTo(135.5f, 132.76f)
                lineTo(140.64f, 111f)
                arcTo(17f, 17f, 0f, false, false, 135.09f, 94f)
                lineToRelative(-17f, -14.49f)
                lineToRelative(22.54f, -1.9f)
                arcTo(17.17f, 17.17f, 0f, false, false, 155f, 67.3f)
                lineToRelative(9f, -20.91f)
                lineToRelative(9f, 20.9f)
                arcToRelative(17.18f, 17.18f, 0f, false, false, 14.38f, 10.36f)
                lineToRelative(22.54f, 1.9f)
                close()
                moveTo(32.49f, 184.49f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineToRelative(52f, -52f)
                arcToRelative(12f, 12f, 0f, true, true, 17f, 17f)
                close()
                moveToRelative(68f, 4f)
                lineToRelative(-52f, 52f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineToRelative(52f, -52f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                close()
                moveToRelative(72f, -17f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 17f)
                lineToRelative(-52f, 52f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineToRelative(52f, -52f)
                arcTo(12f, 12f, 0f, false, true, 172.49f, 171.51f)
                close()
            }
        }.build()
        return _ShootingStar!!
    }

@Suppress("ObjectPropertyName")
private var _ShootingStar: ImageVector? = null
