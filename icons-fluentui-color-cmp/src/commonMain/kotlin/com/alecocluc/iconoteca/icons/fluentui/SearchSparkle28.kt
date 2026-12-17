package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.SearchSparkle28: ImageVector
    get() {
        if (_SearchSparkle28 != null) {
            return _SearchSparkle28!!
        }
        _SearchSparkle28 = ImageVector.Builder(
            name = "SearchSparkle28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFB3E0FF), start = Offset(15.75f, 5.83f), end = Offset(3f, 20f), tileMode = TileMode.Clamp),
            ) {
                moveTo(20f, 11.5f)
                arcToRelative(8.5f, 8.5f, 0f, true, true, -17f, 0f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 17f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0094F0), 1f to Color(0xFF29C3FF), start = Offset(3.21f, 22.58f), end = Offset(22.58f, 6.84f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17.47f, 18.89f)
                arcToRelative(9.5f, 9.5f, 0f, true, true, 1.41f, -1.41f)
                lineToRelative(5.83f, 5.81f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.42f)
                lineToRelative(-5.82f, -5.82f)
                close()
                moveTo(19f, 11.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, -15f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 15f, 0f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.72f to Color(0xFFFFCD0F), 0.99f to Color(0xFFE67505), center = Offset(8.6523f, -14.5747f), radius = 34.3364f, tileMode = TileMode.Clamp),
            ) {
                moveToRelative(24.74f, 10.66f)
                lineToRelative(-0.92f, -0.3f)
                arcToRelative(1.9f, 1.9f, 0f, false, true, -1.2f, -1.2f)
                lineToRelative(-0.3f, -0.92f)
                arcToRelative(0.36f, 0.36f, 0f, false, false, -0.68f, 0f)
                lineToRelative(-0.3f, 0.92f)
                arcToRelative(1.89f, 1.89f, 0f, false, true, -1.18f, 1.2f)
                lineToRelative(-0.92f, 0.3f)
                arcToRelative(0.36f, 0.36f, 0f, false, false, 0f, 0.68f)
                lineToRelative(0.92f, 0.3f)
                arcToRelative(1.9f, 1.9f, 0f, false, true, 1.2f, 1.2f)
                lineToRelative(0.3f, 0.92f)
                arcToRelative(0.36f, 0.36f, 0f, false, false, 0.68f, 0f)
                lineToRelative(0.3f, -0.92f)
                arcToRelative(1.9f, 1.9f, 0f, false, true, 1.2f, -1.2f)
                lineToRelative(0.92f, -0.3f)
                arcToRelative(0.36f, 0.36f, 0f, false, false, 0f, -0.68f)
                horizontalLineToRelative(-0.02f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.7f to Color(0xFFFFCD0F), 0.99f to Color(0xFFE67505), center = Offset(-0.4148f, -25.1787f), radius = 42.9971f, tileMode = TileMode.Clamp),
            ) {
                moveTo(15.43f, 7.12f)
                arcToRelative(3.16f, 3.16f, 0f, false, false, -1.5f, -1.06f)
                lineToRelative(-1.53f, -0.5f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, 0f, -1.13f)
                lineToRelative(1.53f, -0.5f)
                arcToRelative(3.15f, 3.15f, 0f, false, false, 1.96f, -1.96f)
                lineToRelative(0.01f, -0.04f)
                lineToRelative(0.5f, -1.53f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, 1.14f, 0f)
                lineToRelative(0.5f, 1.53f)
                arcToRelative(3.15f, 3.15f, 0f, false, false, 2f, 2f)
                lineToRelative(1.53f, 0.5f)
                horizontalLineToRelative(0.03f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, 0f, 1.14f)
                lineToRelative(-1.53f, 0.5f)
                arcToRelative(3.15f, 3.15f, 0f, false, false, -2f, 2f)
                lineToRelative(-0.5f, 1.53f)
                arcToRelative(0.61f, 0.61f, 0f, false, true, -0.22f, 0.29f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, -0.92f, -0.3f)
                lineToRelative(-0.5f, -1.52f)
                arcToRelative(3.15f, 3.15f, 0f, false, false, -0.5f, -0.95f)
                close()
            }
        }.build()
        return _SearchSparkle28!!
    }

@Suppress("ObjectPropertyName")
private var _SearchSparkle28: ImageVector? = null
