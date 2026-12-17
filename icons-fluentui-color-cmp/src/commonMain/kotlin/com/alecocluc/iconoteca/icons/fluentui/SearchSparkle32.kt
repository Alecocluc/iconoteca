package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.SearchSparkle32: ImageVector
    get() {
        if (_SearchSparkle32 != null) {
            return _SearchSparkle32!!
        }
        _SearchSparkle32 = ImageVector.Builder(
            name = "SearchSparkle32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFB3E0FF), start = Offset(18.75f, 6.5f), end = Offset(3f, 24f), tileMode = TileMode.Clamp),
            ) {
                moveTo(24f, 13.5f)
                arcToRelative(10.5f, 10.5f, 0f, true, true, -21f, 0f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, 21f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0094F0), 1f to Color(0xFF29C3FF), start = Offset(3.42f, 26.16f), end = Offset(26.16f, 7.68f), tileMode = TileMode.Clamp),
            ) {
                moveTo(20.7f, 22.47f)
                arcToRelative(11.5f, 11.5f, 0f, true, true, 1.77f, -1.77f)
                lineToRelative(6.17f, 6.17f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.77f, 1.76f)
                lineToRelative(-6.17f, -6.16f)
                close()
                moveToRelative(1.8f, -8.97f)
                arcToRelative(9f, 9f, 0f, true, false, -18f, 0f)
                arcToRelative(9f, 9f, 0f, false, false, 18f, 0f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.72f to Color(0xFFFFCD0F), 0.99f to Color(0xFFE67505), center = Offset(12.6526f, -12.5743f), radius = 34.3364f, tileMode = TileMode.Clamp),
            ) {
                moveToRelative(28.74f, 12.66f)
                lineToRelative(-0.92f, -0.3f)
                arcToRelative(1.9f, 1.9f, 0f, false, true, -1.2f, -1.2f)
                lineToRelative(-0.3f, -0.92f)
                arcToRelative(0.36f, 0.36f, 0f, false, false, -0.68f, 0f)
                lineToRelative(-0.3f, 0.92f)
                arcToRelative(1.9f, 1.9f, 0f, false, true, -1.18f, 1.2f)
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
                fill = Brush.radialGradient(0.7f to Color(0xFFFFCD0F), 0.99f to Color(0xFFE67505), center = Offset(1.35f, -27.7f), radius = 47.2968f, tileMode = TileMode.Clamp),
            ) {
                moveTo(18.77f, 7.84f)
                arcToRelative(3.49f, 3.49f, 0f, false, false, -1.64f, -1.17f)
                lineToRelative(-1.69f, -0.55f)
                arcToRelative(0.67f, 0.67f, 0f, false, true, 0f, -1.25f)
                lineToRelative(1.69f, -0.55f)
                arcToRelative(3.47f, 3.47f, 0f, false, false, 2.15f, -2.15f)
                lineToRelative(0.01f, -0.04f)
                lineToRelative(0.55f, -1.69f)
                arcToRelative(0.67f, 0.67f, 0f, false, true, 1.25f, 0f)
                lineToRelative(0.55f, 1.69f)
                arcToRelative(3.47f, 3.47f, 0f, false, false, 2.2f, 2.2f)
                lineToRelative(1.68f, 0.54f)
                horizontalLineToRelative(0.04f)
                arcToRelative(0.67f, 0.67f, 0f, false, true, 0f, 1.26f)
                lineToRelative(-1.69f, 0.55f)
                arcToRelative(3.47f, 3.47f, 0f, false, false, -2.2f, 2.2f)
                lineToRelative(-0.54f, 1.68f)
                lineToRelative(-0.02f, 0.04f)
                arcToRelative(0.66f, 0.66f, 0f, false, true, -1.24f, -0.04f)
                lineToRelative(-0.54f, -1.69f)
                arcToRelative(3.46f, 3.46f, 0f, false, false, -0.56f, -1.03f)
                close()
            }
        }.build()
        return _SearchSparkle32!!
    }

@Suppress("ObjectPropertyName")
private var _SearchSparkle32: ImageVector? = null
