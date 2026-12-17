package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.AnimalPawPrint32: ImageVector
    get() {
        if (_AnimalPawPrint32 != null) {
            return _AnimalPawPrint32!!
        }
        _AnimalPawPrint32 = ImageVector.Builder(
            name = "AnimalPawPrint32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFFFF921F), 1f to Color(0xFFEB4824), start = Offset(11.28f, 14.99f), end = Offset(18.25f, 28.35f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 13f)
                arcToRelative(9f, 9f, 0f, false, false, -8.98f, 9.68f)
                arcToRelative(5.16f, 5.16f, 0f, false, false, 2.7f, 4.12f)
                arcToRelative(9.7f, 9.7f, 0f, false, false, 4.83f, 1.2f)
                horizontalLineToRelative(2.9f)
                arcToRelative(9.7f, 9.7f, 0f, false, false, 4.82f, -1.2f)
                arcTo(5.16f, 5.16f, 0f, false, false, 25f, 22f)
                arcToRelative(9f, 9f, 0f, false, false, -9f, -9f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFEB4824), 1f to Color(0xFFFF921F), center = Offset(16.8f, 15.86f), radius = 15.4286f, tileMode = TileMode.Clamp),
            ) {
                moveTo(8.5f, 6.75f)
                curveTo(8.5f, 4.88f, 9.78f, 3f, 11.75f, 3f)
                reflectiveCurveTo(15f, 4.88f, 15f, 6.75f)
                reflectiveCurveToRelative(-1.28f, 3.75f, -3.25f, 3.75f)
                reflectiveCurveTo(8.5f, 8.62f, 8.5f, 6.75f)
                close()
                moveToRelative(8.5f, 0f)
                curveTo(17f, 4.88f, 18.28f, 3f, 20.25f, 3f)
                reflectiveCurveToRelative(3.25f, 1.88f, 3.25f, 3.75f)
                reflectiveCurveToRelative(-1.28f, 3.75f, -3.25f, 3.75f)
                reflectiveCurveTo(17f, 8.62f, 17f, 6.75f)
                close()
                moveToRelative(7f, 4.5f)
                curveToRelative(0f, -1.87f, 1.28f, -3.75f, 3.25f, -3.75f)
                reflectiveCurveToRelative(3.25f, 1.88f, 3.25f, 3.75f)
                reflectiveCurveTo(29.22f, 15f, 27.25f, 15f)
                reflectiveCurveTo(24f, 13.12f, 24f, 11.25f)
                close()
                moveToRelative(-22.5f, 0f)
                curveToRelative(0f, -1.87f, 1.28f, -3.75f, 3.25f, -3.75f)
                reflectiveCurveTo(8f, 9.38f, 8f, 11.25f)
                reflectiveCurveTo(6.72f, 15f, 4.75f, 15f)
                reflectiveCurveTo(1.5f, 13.12f, 1.5f, 11.25f)
                close()
            }
        }.build()
        return _AnimalPawPrint32!!
    }

@Suppress("ObjectPropertyName")
private var _AnimalPawPrint32: ImageVector? = null
