package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.AnimalPawPrint20: ImageVector
    get() {
        if (_AnimalPawPrint20 != null) {
            return _AnimalPawPrint20!!
        }
        _AnimalPawPrint20 = ImageVector.Builder(
            name = "AnimalPawPrint20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0.13f to Color(0xFFFF921F), 1f to Color(0xFFEB4824), start = Offset(6.85f, 9.2f), end = Offset(10.78f, 17.55f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4f, 14f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                curveToRelative(0f, 0.99f, -0.5f, 1.75f, -1.21f, 2.25f)
                curveToRelative(-0.7f, 0.5f, -1.6f, 0.75f, -2.48f, 0.75f)
                horizontalLineTo(7.69f)
                curveToRelative(-0.88f, 0f, -1.78f, -0.25f, -2.48f, -0.75f)
                arcTo(2.72f, 2.72f, 0f, false, true, 4f, 14f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.radialGradient(0f to Color(0xFFEB4824), 1f to Color(0xFFFF921F), center = Offset(10.5f, 9.5f), radius = 9f, tileMode = TileMode.Clamp),
            ) {
                moveTo(5.5f, 4.25f)
                curveToRelative(0f, -1.17f, 0.83f, -2.25f, 2f, -2.25f)
                reflectiveCurveToRelative(2f, 1.08f, 2f, 2.25f)
                reflectiveCurveToRelative(-0.83f, 2.25f, -2f, 2.25f)
                reflectiveCurveToRelative(-2f, -1.08f, -2f, -2.25f)
                close()
                moveTo(3f, 4.5f)
                curveToRelative(-1.17f, 0f, -2f, 1.08f, -2f, 2.25f)
                reflectiveCurveTo(1.83f, 9f, 3f, 9f)
                reflectiveCurveToRelative(2f, -1.08f, 2f, -2.25f)
                reflectiveCurveTo(4.17f, 4.5f, 3f, 4.5f)
                close()
                moveToRelative(12f, 2.25f)
                curveToRelative(0f, -1.17f, 0.83f, -2.25f, 2f, -2.25f)
                reflectiveCurveToRelative(2f, 1.08f, 2f, 2.25f)
                reflectiveCurveTo(18.17f, 9f, 17f, 9f)
                reflectiveCurveToRelative(-2f, -1.08f, -2f, -2.25f)
                close()
                moveToRelative(-4.5f, -2.5f)
                curveToRelative(0f, -1.17f, 0.83f, -2.25f, 2f, -2.25f)
                reflectiveCurveToRelative(2f, 1.08f, 2f, 2.25f)
                reflectiveCurveToRelative(-0.83f, 2.25f, -2f, 2.25f)
                reflectiveCurveToRelative(-2f, -1.08f, -2f, -2.25f)
                close()
            }
        }.build()
        return _AnimalPawPrint20!!
    }

@Suppress("ObjectPropertyName")
private var _AnimalPawPrint20: ImageVector? = null
