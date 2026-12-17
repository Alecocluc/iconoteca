package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.AnimalPawPrint16: ImageVector
    get() {
        if (_AnimalPawPrint16 != null) {
            return _AnimalPawPrint16!!
        }
        _AnimalPawPrint16 = ImageVector.Builder(
            name = "AnimalPawPrint16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFFFF921F), 1f to Color(0xFFEB4824), start = Offset(5.38f, 7.93f), end = Offset(8.29f, 14.58f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 7f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, 5f)
                curveToRelative(0f, 1.3f, 1.21f, 2f, 2.29f, 2f)
                horizontalLineToRelative(5.42f)
                curveToRelative(1.08f, 0f, 2.29f, -0.7f, 2.29f, -2f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, -5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFEB4824), 1f to Color(0xFFFF921F), center = Offset(8.4f, 8.43f), radius = 7.7143f, tileMode = TileMode.Clamp),
            ) {
                moveTo(8.5f, 3.88f)
                curveToRelative(0f, -0.94f, 0.64f, -1.88f, 1.63f, -1.88f)
                curveToRelative(0.98f, 0f, 1.62f, 0.94f, 1.62f, 1.88f)
                curveToRelative(0f, 0.93f, -0.64f, 1.87f, -1.63f, 1.87f)
                curveToRelative(-0.98f, 0f, -1.62f, -0.94f, -1.62f, -1.88f)
                close()
                moveToRelative(-6.13f, 0.37f)
                curveToRelative(-0.98f, 0f, -1.62f, 0.94f, -1.62f, 1.88f)
                curveTo(0.75f, 7.05f, 1.39f, 8f, 2.38f, 8f)
                curveTo(3.35f, 8f, 4f, 7.06f, 4f, 6.12f)
                curveToRelative(0f, -0.93f, -0.64f, -1.87f, -1.63f, -1.87f)
                close()
                moveToRelative(11.25f, 0f)
                curveToRelative(-0.98f, 0f, -1.62f, 0.94f, -1.62f, 1.88f)
                curveToRelative(0f, 0.93f, 0.64f, 1.87f, 1.63f, 1.87f)
                curveToRelative(0.98f, 0f, 1.62f, -0.94f, 1.62f, -1.88f)
                curveToRelative(0f, -0.93f, -0.64f, -1.87f, -1.63f, -1.87f)
                close()
                moveTo(5.88f, 2f)
                curveToRelative(-1f, 0f, -1.63f, 0.94f, -1.63f, 1.88f)
                curveToRelative(0f, 0.93f, 0.64f, 1.87f, 1.63f, 1.87f)
                curveToRelative(0.98f, 0f, 1.62f, -0.94f, 1.62f, -1.88f)
                curveTo(7.5f, 2.94f, 6.86f, 2f, 5.87f, 2f)
                close()
            }
        }.build()
        return _AnimalPawPrint16!!
    }

@Suppress("ObjectPropertyName")
private var _AnimalPawPrint16: ImageVector? = null
