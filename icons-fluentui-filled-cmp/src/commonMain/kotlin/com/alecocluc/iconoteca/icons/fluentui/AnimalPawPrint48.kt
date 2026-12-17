package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AnimalPawPrint48: ImageVector
    get() {
        if (_AnimalPawPrint48 != null) {
            return _AnimalPawPrint48!!
        }
        _AnimalPawPrint48 = ImageVector.Builder(
            name = "AnimalPawPrint48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.25f, 6f)
                curveToRelative(-2.84f, 0f, -4.75f, 2.7f, -4.75f, 5.5f)
                reflectiveCurveToRelative(1.91f, 5.5f, 4.75f, 5.5f)
                reflectiveCurveTo(23f, 14.3f, 23f, 11.5f)
                reflectiveCurveTo(21.09f, 6f, 18.25f, 6f)
                close()
                moveTo(3f, 17.5f)
                curveTo(3f, 14.7f, 4.91f, 12f, 7.75f, 12f)
                reflectiveCurveToRelative(4.75f, 2.7f, 4.75f, 5.5f)
                reflectiveCurveTo(10.59f, 23f, 7.75f, 23f)
                reflectiveCurveTo(3f, 20.3f, 3f, 17.5f)
                close()
                moveToRelative(22.5f, -6f)
                curveToRelative(0f, -2.8f, 1.91f, -5.5f, 4.75f, -5.5f)
                reflectiveCurveTo(35f, 8.7f, 35f, 11.5f)
                reflectiveCurveTo(33.09f, 17f, 30.25f, 17f)
                reflectiveCurveToRelative(-4.75f, -2.7f, -4.75f, -5.5f)
                close()
                moveToRelative(10f, 6f)
                curveToRelative(0f, -2.8f, 1.91f, -5.5f, 4.75f, -5.5f)
                reflectiveCurveTo(45f, 14.7f, 45f, 17.5f)
                reflectiveCurveTo(43.09f, 23f, 40.25f, 23f)
                reflectiveCurveToRelative(-4.75f, -2.7f, -4.75f, -5.5f)
                close()
                moveTo(10f, 34f)
                arcToRelative(14f, 14f, 0f, true, true, 28f, 0.5f)
                arcToRelative(7f, 7f, 0f, false, true, -3.36f, 5.7f)
                arcToRelative(11.98f, 11.98f, 0f, false, true, -6.47f, 1.8f)
                horizontalLineToRelative(-8.34f)
                curveToRelative(-2.26f, 0f, -4.62f, -0.59f, -6.47f, -1.8f)
                arcTo(7f, 7f, 0f, false, true, 10f, 34f)
                close()
            }
        }.build()
        return _AnimalPawPrint48!!
    }

@Suppress("ObjectPropertyName")
private var _AnimalPawPrint48: ImageVector? = null
