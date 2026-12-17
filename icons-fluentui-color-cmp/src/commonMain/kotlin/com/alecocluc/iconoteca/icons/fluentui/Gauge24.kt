package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Gauge24: ImageVector
    get() {
        if (_Gauge24 != null) {
            return _Gauge24!!
        }
        _Gauge24 = ImageVector.Builder(
            name = "Gauge24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF4F4F4), 1f to Color(0xFFCBCBCB), start = Offset(9.14f, 2f), end = Offset(16.81f, 20.92f), tileMode = TileMode.Clamp),
            ) {
                moveTo(22f, 12f)
                arcToRelative(10f, 10f, 0f, true, true, -20f, 0f)
                arcToRelative(10f, 10f, 0f, false, true, 20f, 0f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF42B870), 0.5f to Color(0xFFFF921F), 1f to Color(0xFFE82C41), center = Offset(4.46f, 17.32f), radius = 15.6599f, tileMode = TileMode.Clamp),
            ) {
                moveTo(7.93f, 16.07f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                arcToRelative(7.25f, 7.25f, 0f, false, true, 6.8f, -12.19f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -0.34f, 1.46f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, -5.4f, 9.67f)
                close()
                moveToRelative(9.96f, -6.93f)
                curveToRelative(0.39f, -0.14f, 0.82f, 0.07f, 0.95f, 0.46f)
                arcToRelative(7.25f, 7.25f, 0f, false, true, -1.71f, 7.53f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, 1.36f, -5.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.46f, -0.96f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x0042B870), 0.58f to Color(0xFF42B870), start = Offset(8.5f, 14f), end = Offset(6.18f, 16.71f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7.93f, 16.07f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                arcToRelative(7.25f, 7.25f, 0f, false, true, 6.8f, -12.19f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -0.34f, 1.46f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, -5.4f, 9.67f)
                close()
                moveToRelative(9.96f, -6.93f)
                curveToRelative(0.39f, -0.14f, 0.82f, 0.07f, 0.95f, 0.46f)
                arcToRelative(7.25f, 7.25f, 0f, false, true, -1.71f, 7.53f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, 1.36f, -5.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.46f, -0.96f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00E82C41), 0.56f to Color(0xFFE82C41), start = Offset(15.48f, 14.39f), end = Offset(17.82f, 16.71f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7.93f, 16.07f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                arcToRelative(7.25f, 7.25f, 0f, false, true, 6.8f, -12.19f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -0.34f, 1.46f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, -5.4f, 9.67f)
                close()
                moveToRelative(9.96f, -6.93f)
                curveToRelative(0.39f, -0.14f, 0.82f, 0.07f, 0.95f, 0.46f)
                arcToRelative(7.25f, 7.25f, 0f, false, true, -1.71f, 7.53f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, 1.36f, -5.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.46f, -0.96f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF2764E7), start = Offset(10.02f, 6.52f), end = Offset(15.17f, 13.14f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15.88f, 6.67f)
                arcToRelative(0.63f, 0.63f, 0f, false, true, 0.96f, 0.76f)
                lineToRelative(-0.13f, 0.25f)
                arcToRelative(424.74f, 424.74f, 0f, false, true, -2.57f, 4.87f)
                arcToRelative(37.12f, 37.12f, 0f, false, true, -0.77f, 1.3f)
                arcToRelative(1.88f, 1.88f, 0f, false, true, -2.94f, -2.33f)
                arcToRelative(37.56f, 37.56f, 0f, false, true, 1.1f, -1.05f)
                arcToRelative(154.67f, 154.67f, 0f, false, true, 4.14f, -3.62f)
                lineToRelative(0.2f, -0.18f)
                close()
            }
        }.build()
        return _Gauge24!!
    }

@Suppress("ObjectPropertyName")
private var _Gauge24: ImageVector? = null
