package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.HolidayVillage: ImageVector
    get() {
        if (_HolidayVillage != null) {
            return _HolidayVillage!!
        }
        _HolidayVillage = ImageVector.Builder(
            name = "HolidayVillage",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 20f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineTo(8.76f)
                curveToRelative(0f, -0.27f, -0.11f, -0.52f, -0.29f, -0.71f)
                lineToRelative(-3.76f, -3.76f)
                curveToRelative(-0.19f, -0.18f, -0.44f, -0.29f, -0.71f, -0.29f)
                curveToRelative(-0.89f, 0f, -1.34f, 1.08f, -0.71f, 1.71f)
                lineToRelative(3.32f, 3.32f)
                curveToRelative(0.1f, 0.09f, 0.15f, 0.22f, 0.15f, 0.35f)
                verticalLineTo(19f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                close()
                moveToRelative(4f, 0f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineTo(7.11f)
                curveToRelative(0f, -0.26f, -0.11f, -0.52f, -0.29f, -0.71f)
                lineToRelative(-2.1f, -2.11f)
                curveToRelative(-0.19f, -0.18f, -0.45f, -0.29f, -0.71f, -0.29f)
                curveToRelative(-0.9f, 0f, -1.34f, 1.08f, -0.71f, 1.71f)
                lineToRelative(1.67f, 1.67f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.14f, 0.35f)
                verticalLineTo(19f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                close()
                moveTo(8f, 15f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-8.59f)
                curveToRelative(0f, -0.27f, -0.11f, -0.52f, -0.29f, -0.71f)
                lineToRelative(-5f, -5f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineToRelative(-5f, 5f)
                curveToRelative(-0.19f, 0.19f, -0.3f, 0.45f, -0.3f, 0.71f)
                verticalLineTo(19f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                close()
                moveToRelative(0f, -2f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
            }
        }.build()
        return _HolidayVillage!!
    }

@Suppress("ObjectPropertyName")
private var _HolidayVillage: ImageVector? = null
