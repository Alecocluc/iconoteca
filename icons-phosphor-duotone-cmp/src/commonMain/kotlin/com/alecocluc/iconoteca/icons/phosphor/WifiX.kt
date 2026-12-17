package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.WifiX: ImageVector
    get() {
        if (_WifiX != null) {
            return _WifiX!!
        }
        _WifiX = ImageVector.Builder(
            name = "WifiX",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224.39f, 104.34f)
                lineTo(134.15f, 213.12f)
                arcToRelative(8f, 8f, 0f, false, true, -12.3f, 0f)
                lineTo(17.8f, 87.69f)
                arcToRelative(7.79f, 7.79f, 0f, false, true, 1.31f, -11.21f)
                arcTo(179.58f, 179.58f, 0f, false, true, 128f, 40f)
                arcToRelative(181.82f, 181.82f, 0f, false, true, 33.06f, 3f)
                arcToRelative(7.94f, 7.94f, 0f, false, true, 4.17f, 2.21f)
                lineTo(224f, 104f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(229.66f, 98.34f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineTo(200f, 91.31f)
                lineToRelative(-18.34f, 18.35f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineTo(188.69f, 80f)
                lineTo(170.34f, 61.66f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(200f, 68.69f)
                lineToRelative(18.34f, -18.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                lineTo(211.31f, 80f)
                close()
                moveToRelative(-26.43f, 31.5f)
                arcToRelative(8f, 8f, 0f, false, false, -11.26f, 1f)
                lineTo(128f, 208f)
                lineTo(24.09f, 82.74f)
                arcTo(170.76f, 170.76f, 0f, false, true, 128f, 48f)
                curveToRelative(5.11f, 0f, 10.25f, 0.22f, 15.3f, 0.67f)
                arcToRelative(8f, 8f, 0f, true, false, 1.4f, -15.94f)
                curveToRelative(-5.51f, -0.48f, -11.13f, -0.73f, -16.7f, -0.73f)
                arcTo(186.67f, 186.67f, 0f, false, false, 14.28f, 70.1f)
                arcTo(15.93f, 15.93f, 0f, false, false, 8.11f, 80.91f)
                arcTo(15.65f, 15.65f, 0f, false, false, 11.65f, 92.8f)
                lineToRelative(104f, 125.43f)
                arcTo(15.93f, 15.93f, 0f, false, false, 128f, 224f)
                horizontalLineToRelative(0f)
                arcToRelative(15.93f, 15.93f, 0f, false, false, 12.31f, -5.77f)
                lineToRelative(64f, -77.12f)
                arcTo(8f, 8f, 0f, false, false, 203.23f, 129.84f)
                close()
            }
        }.build()
        return _WifiX!!
    }

@Suppress("ObjectPropertyName")
private var _WifiX: ImageVector? = null
