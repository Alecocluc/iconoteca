package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Diversity24: ImageVector
    get() {
        if (_Diversity24 != null) {
            return _Diversity24!!
        }
        _Diversity24 = ImageVector.Builder(
            name = "Diversity24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF52D17C), 1f to Color(0xFF22918B), start = Offset(8.34f, 8.89f), end = Offset(19.21f, 20.11f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17.63f, 12.74f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.25f, 0f)
                lineToRelative(-2.75f, 1.6f)
                curveToRelative(-0.39f, 0.21f, -0.63f, 0.63f, -0.63f, 1.07f)
                verticalLineToRelative(3.18f)
                curveToRelative(0f, 0.44f, 0.24f, 0.86f, 0.63f, 1.08f)
                lineToRelative(2.74f, 1.59f)
                curveToRelative(0.4f, 0.22f, 0.87f, 0.22f, 1.25f, 0f)
                lineToRelative(2.75f, -1.6f)
                curveToRelative(0.39f, -0.21f, 0.63f, -0.63f, 0.63f, -1.07f)
                verticalLineTo(15.4f)
                curveToRelative(0f, -0.44f, -0.24f, -0.86f, -0.63f, -1.08f)
                lineToRelative(-2.75f, -1.59f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFCD0F), 1f to Color(0xFFFE8401), start = Offset(9.67f, -1f), end = Offset(19.5f, 11.75f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15.25f, 3f)
                curveTo(14.01f, 3f, 13f, 4f, 13f, 5.25f)
                verticalLineToRelative(3.5f)
                curveTo(13f, 9.99f, 14f, 11f, 15.25f, 11f)
                horizontalLineToRelative(3.5f)
                curveTo(19.99f, 11f, 21f, 10f, 21f, 8.75f)
                verticalLineToRelative(-3.5f)
                curveTo(21f, 4.01f, 20f, 3f, 18.75f, 3f)
                horizontalLineToRelative(-3.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF2764E7), start = Offset(3f, 13f), end = Offset(11f, 21f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7f, 13f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF24A9D), 1f to Color(0xFFD7257D), start = Offset(3.29f, 4.5f), end = Offset(8.81f, 10.24f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5.55f, 3.9f)
                curveToRelative(0.6f, -1.2f, 2.3f, -1.2f, 2.9f, 0f)
                lineToRelative(2.37f, 4.71f)
                arcTo(1.64f, 1.64f, 0f, false, true, 9.37f, 11f)
                horizontalLineTo(4.63f)
                curveToRelative(-1.22f, 0f, -2f, -1.3f, -1.45f, -2.39f)
                lineTo(5.55f, 3.9f)
                close()
            }
        }.build()
        return _Diversity24!!
    }

@Suppress("ObjectPropertyName")
private var _Diversity24: ImageVector? = null
