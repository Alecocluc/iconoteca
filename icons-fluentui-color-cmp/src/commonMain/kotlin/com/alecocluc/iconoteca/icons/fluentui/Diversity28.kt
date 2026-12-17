package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Diversity28: ImageVector
    get() {
        if (_Diversity28 != null) {
            return _Diversity28!!
        }
        _Diversity28 = ImageVector.Builder(
            name = "Diversity28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF52D17C), 1f to Color(0xFF22918B), start = Offset(9.18f, 9.78f), end = Offset(22.88f, 23.8f), tileMode = TileMode.Clamp),
            ) {
                moveTo(20.62f, 14.6f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.25f, 0f)
                lineToRelative(-3.74f, 2.16f)
                curveToRelative(-0.39f, 0.22f, -0.62f, 0.63f, -0.62f, 1.08f)
                verticalLineToRelative(4.32f)
                curveToRelative(0f, 0.45f, 0.23f, 0.86f, 0.62f, 1.08f)
                lineToRelative(3.74f, 2.17f)
                curveToRelative(0.4f, 0.22f, 0.87f, 0.22f, 1.25f, 0f)
                lineToRelative(3.75f, -2.17f)
                curveToRelative(0.39f, -0.22f, 0.62f, -0.63f, 0.62f, -1.08f)
                verticalLineToRelative(-4.32f)
                curveToRelative(0f, -0.45f, -0.23f, -0.86f, -0.62f, -1.08f)
                lineToRelative(-3.75f, -2.17f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF2764E7), start = Offset(3f, 15f), end = Offset(13f, 25f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 15f)
                arcToRelative(5f, 5f, 0f, true, false, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, -10f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFCD0F), 1f to Color(0xFFFE8401), start = Offset(10.83f, -2f), end = Offset(23.13f, 13.94f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17.75f, 3f)
                arcTo(2.75f, 2.75f, 0f, false, false, 15f, 5.75f)
                verticalLineToRelative(4.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 17.75f, 13f)
                horizontalLineToRelative(4.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 25f, 10.25f)
                verticalLineToRelative(-4.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 22.25f, 3f)
                horizontalLineToRelative(-4.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF24A9D), 1f to Color(0xFFD7257D), start = Offset(3.36f, 4.88f), end = Offset(10.26f, 12.05f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9.81f, 4.12f)
                arcToRelative(2.02f, 2.02f, 0f, false, false, -3.62f, 0f)
                lineToRelative(-2.97f, 5.9f)
                arcTo(2.05f, 2.05f, 0f, false, false, 5.04f, 13f)
                horizontalLineToRelative(5.92f)
                curveToRelative(1.52f, 0f, 2.5f, -1.62f, 1.82f, -2.98f)
                lineTo(9.8f, 4.12f)
                close()
            }
        }.build()
        return _Diversity28!!
    }

@Suppress("ObjectPropertyName")
private var _Diversity28: ImageVector? = null
