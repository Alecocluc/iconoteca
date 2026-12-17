package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Diversity48: ImageVector
    get() {
        if (_Diversity48 != null) {
            return _Diversity48!!
        }
        _Diversity48 = ImageVector.Builder(
            name = "Diversity48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF52D17C), 1f to Color(0xFF22918B), start = Offset(16.68f, 17.56f), end = Offset(38.74f, 40.03f), tileMode = TileMode.Clamp),
            ) {
                moveTo(34.9f, 25.27f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -1.76f, 0f)
                lineToRelative(-6.25f, 3.61f)
                curveToRelative(-0.54f, 0.32f, -0.88f, 0.9f, -0.88f, 1.52f)
                verticalLineToRelative(7.22f)
                curveToRelative(0f, 0.63f, 0.34f, 1.2f, 0.88f, 1.52f)
                lineToRelative(6.25f, 3.6f)
                curveToRelative(0.55f, 0.32f, 1.21f, 0.32f, 1.75f, 0f)
                lineToRelative(6.26f, -3.6f)
                curveToRelative(0.54f, -0.32f, 0.87f, -0.9f, 0.87f, -1.52f)
                verticalLineTo(30.4f)
                curveToRelative(0f, -0.63f, -0.33f, -1.2f, -0.87f, -1.52f)
                lineToRelative(-6.26f, -3.6f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF2764E7), start = Offset(6f, 26f), end = Offset(22f, 42f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 26f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFCD0F), 1f to Color(0xFFFE8401), start = Offset(19.33f, -2f), end = Offset(39f, 23.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(30.75f, 6f)
                arcTo(4.75f, 4.75f, 0f, false, false, 26f, 10.75f)
                verticalLineToRelative(6.5f)
                arcTo(4.75f, 4.75f, 0f, false, false, 30.75f, 22f)
                horizontalLineToRelative(6.5f)
                arcTo(4.75f, 4.75f, 0f, false, false, 42f, 17.25f)
                verticalLineToRelative(-6.5f)
                arcTo(4.75f, 4.75f, 0f, false, false, 37.25f, 6f)
                horizontalLineToRelative(-6.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF24A9D), 1f to Color(0xFFD7257D), start = Offset(6.58f, 9f), end = Offset(17.62f, 20.47f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16.9f, 7.8f)
                arcToRelative(3.24f, 3.24f, 0f, false, false, -5.8f, 0f)
                lineToRelative(-4.74f, 9.43f)
                arcTo(3.28f, 3.28f, 0f, false, false, 9.26f, 22f)
                horizontalLineToRelative(9.49f)
                curveToRelative(2.43f, 0f, 4f, -2.59f, 2.9f, -4.77f)
                lineTo(16.9f, 7.8f)
                close()
            }
        }.build()
        return _Diversity48!!
    }

@Suppress("ObjectPropertyName")
private var _Diversity48: ImageVector? = null
