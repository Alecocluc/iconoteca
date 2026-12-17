package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.AnimalPawPrint24: ImageVector
    get() {
        if (_AnimalPawPrint24 != null) {
            return _AnimalPawPrint24!!
        }
        _AnimalPawPrint24 = ImageVector.Builder(
            name = "AnimalPawPrint24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFFFF921F), 1f to Color(0xFFEB4824), start = Offset(8.33f, 11.46f), end = Offset(13.27f, 21.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 10f)
                arcToRelative(7f, 7f, 0f, false, false, -7f, 7f)
                arcToRelative(3.6f, 3.6f, 0f, false, false, 1.7f, 3.04f)
                curveToRelative(0.96f, 0.65f, 2.2f, 0.96f, 3.38f, 0.96f)
                horizontalLineToRelative(3.84f)
                curveToRelative(1.18f, 0f, 2.42f, -0.31f, 3.38f, -0.96f)
                arcTo(3.6f, 3.6f, 0f, false, false, 19f, 17f)
                arcToRelative(7f, 7f, 0f, false, false, -7f, -7f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFEB4824), 1f to Color(0xFFFF921F), center = Offset(12.61f, 12.14f), radius = 11.5714f, tileMode = TileMode.Clamp),
            ) {
                moveTo(6.25f, 5.25f)
                curveToRelative(0f, -1.42f, 1.03f, -2.75f, 2.5f, -2.75f)
                reflectiveCurveToRelative(2.5f, 1.33f, 2.5f, 2.75f)
                reflectiveCurveTo(10.22f, 8f, 8.75f, 8f)
                reflectiveCurveToRelative(-2.5f, -1.33f, -2.5f, -2.75f)
                close()
                moveTo(1f, 8.75f)
                curveTo(1f, 7.33f, 2.03f, 6f, 3.5f, 6f)
                reflectiveCurveTo(6f, 7.33f, 6f, 8.75f)
                reflectiveCurveTo(4.97f, 11.5f, 3.5f, 11.5f)
                reflectiveCurveTo(1f, 10.17f, 1f, 8.75f)
                close()
                moveToRelative(11.75f, -3.5f)
                curveToRelative(0f, -1.42f, 1.03f, -2.75f, 2.5f, -2.75f)
                reflectiveCurveToRelative(2.5f, 1.33f, 2.5f, 2.75f)
                reflectiveCurveTo(16.72f, 8f, 15.25f, 8f)
                reflectiveCurveToRelative(-2.5f, -1.33f, -2.5f, -2.75f)
                close()
                moveTo(18f, 8.75f)
                curveTo(18f, 7.33f, 19.03f, 6f, 20.5f, 6f)
                reflectiveCurveTo(23f, 7.33f, 23f, 8.75f)
                reflectiveCurveToRelative(-1.03f, 2.75f, -2.5f, 2.75f)
                reflectiveCurveTo(18f, 10.17f, 18f, 8.75f)
                close()
            }
        }.build()
        return _AnimalPawPrint24!!
    }

@Suppress("ObjectPropertyName")
private var _AnimalPawPrint24: ImageVector? = null
