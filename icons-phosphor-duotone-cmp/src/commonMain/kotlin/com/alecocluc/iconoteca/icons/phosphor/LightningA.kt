package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.LightningA: ImageVector
    get() {
        if (_LightningA != null) {
            return _LightningA!!
        }
        _LightningA = ImageVector.Builder(
            name = "LightningA",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(72.8f, 216f)
                lineTo(88f, 152f)
                lineTo(32f, 126.86f)
                lineTo(127.2f, 24f)
                lineTo(112f, 88f)
                lineToRelative(56f, 25.14f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(175.84f, 111.54f)
                arcToRelative(8f, 8f, 0f, false, false, -4.56f, -5.7f)
                lineToRelative(-50f, -22.43f)
                lineTo(135f, 25.85f)
                arcToRelative(8f, 8f, 0f, false, false, -13.65f, -7.28f)
                lineTo(26.13f, 121.42f)
                arcToRelative(8f, 8f, 0f, false, false, 2.59f, 12.73f)
                lineToRelative(50f, 22.44f)
                lineTo(65f, 214.15f)
                arcToRelative(8f, 8f, 0f, false, false, 13.65f, 7.28f)
                lineToRelative(95.2f, -102.85f)
                arcTo(8f, 8f, 0f, false, false, 175.84f, 111.54f)
                close()
                moveTo(87.62f, 188.21f)
                lineToRelative(8.16f, -34.36f)
                arcToRelative(8f, 8f, 0f, false, false, -4.5f, -9.15f)
                lineTo(45.43f, 124.12f)
                lineToRelative(66.95f, -72.33f)
                lineToRelative(-8.16f, 34.36f)
                arcToRelative(8f, 8f, 0f, false, false, 4.5f, 9.15f)
                lineToRelative(45.84f, 20.58f)
                close()
                moveToRelative(151.53f, 24.21f)
                lineToRelative(-36f, -72f)
                arcToRelative(8f, 8f, 0f, false, false, -14.31f, 0f)
                lineToRelative(-36f, 72f)
                arcToRelative(8f, 8f, 0f, false, false, 14.31f, 7.16f)
                lineTo(176.94f, 200f)
                horizontalLineToRelative(38.11f)
                lineToRelative(9.79f, 19.58f)
                arcTo(8f, 8f, 0f, false, false, 232f, 224f)
                arcToRelative(8f, 8f, 0f, false, false, 7.15f, -11.58f)
                close()
                moveTo(184.94f, 184f)
                lineTo(196f, 161.89f)
                lineTo(207.05f, 184f)
                close()
            }
        }.build()
        return _LightningA!!
    }

@Suppress("ObjectPropertyName")
private var _LightningA: ImageVector? = null
