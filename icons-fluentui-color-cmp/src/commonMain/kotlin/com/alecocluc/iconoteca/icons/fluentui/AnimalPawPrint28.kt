package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.AnimalPawPrint28: ImageVector
    get() {
        if (_AnimalPawPrint28 != null) {
            return _AnimalPawPrint28!!
        }
        _AnimalPawPrint28 = ImageVector.Builder(
            name = "AnimalPawPrint28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFFFF921F), 1f to Color(0xFFEB4824), start = Offset(9.8f, 12.73f), end = Offset(15.76f, 24.43f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 11f)
                arcToRelative(8f, 8f, 0f, false, false, -7.98f, 8.5f)
                arcToRelative(4.3f, 4.3f, 0f, false, false, 2.17f, 3.45f)
                arcTo(7.8f, 7.8f, 0f, false, false, 12.21f, 24f)
                horizontalLineToRelative(3.58f)
                arcToRelative(7.8f, 7.8f, 0f, false, false, 4.02f, -1.05f)
                arcTo(4.3f, 4.3f, 0f, false, false, 22f, 19f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFEB4824), 1f to Color(0xFFFF921F), center = Offset(14.7f, 13.71f), radius = 12.8571f, tileMode = TileMode.Clamp),
            ) {
                moveTo(14.75f, 6.25f)
                curveToRelative(0f, -1.68f, 1.18f, -3.25f, 2.88f, -3.25f)
                reflectiveCurveToRelative(2.87f, 1.57f, 2.87f, 3.25f)
                reflectiveCurveToRelative(-1.18f, 3.25f, -2.88f, 3.25f)
                reflectiveCurveToRelative(-2.87f, -1.57f, -2.87f, -3.25f)
                close()
                moveToRelative(-13.5f, 3.5f)
                curveToRelative(0f, -1.68f, 1.18f, -3.25f, 2.88f, -3.25f)
                reflectiveCurveTo(7f, 8.07f, 7f, 9.75f)
                reflectiveCurveTo(5.82f, 13f, 4.12f, 13f)
                reflectiveCurveToRelative(-2.87f, -1.57f, -2.87f, -3.25f)
                close()
                moveToRelative(19.75f, 0f)
                curveToRelative(0f, -1.68f, 1.18f, -3.25f, 2.88f, -3.25f)
                reflectiveCurveToRelative(2.87f, 1.57f, 2.87f, 3.25f)
                reflectiveCurveTo(25.57f, 13f, 23.87f, 13f)
                reflectiveCurveTo(21f, 11.43f, 21f, 9.75f)
                close()
                moveTo(7.5f, 6.25f)
                curveTo(7.5f, 4.57f, 8.68f, 3f, 10.38f, 3f)
                reflectiveCurveToRelative(2.87f, 1.57f, 2.87f, 3.25f)
                reflectiveCurveToRelative(-1.18f, 3.25f, -2.88f, 3.25f)
                reflectiveCurveTo(7.5f, 7.93f, 7.5f, 6.25f)
                close()
            }
        }.build()
        return _AnimalPawPrint28!!
    }

@Suppress("ObjectPropertyName")
private var _AnimalPawPrint28: ImageVector? = null
