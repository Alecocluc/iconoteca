package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.NoMeals: ImageVector
    get() {
        if (_NoMeals != null) {
            return _NoMeals!!
        }
        _NoMeals = ImageVector.Builder(
            name = "NoMeals",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21f, 18.17f)
                lineToRelative(-2f, -2f)
                verticalLineTo(14f)
                horizontalLineToRelative(-1f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.49f, 1.6f, -3.32f, 3.76f, -3.85f)
                curveToRelative(0.63f, -0.15f, 1.24f, 0.33f, 1.24f, 0.98f)
                verticalLineToRelative(15.04f)
                close()
                moveToRelative(0.19f, 4.44f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, -1.41f, 0f)
                lineToRelative(-9.76f, -9.76f)
                curveToRelative(-0.33f, 0.09f, -0.66f, 0.15f, -1.02f, 0.15f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-8f)
                curveToRelative(-2.21f, 0f, -4f, -1.79f, -4f, -4f)
                verticalLineTo(5.83f)
                lineTo(1.39f, 4.22f)
                arcTo(0.996f, 0.996f, 0f, true, true, 2.8f, 2.81f)
                lineToRelative(18.38f, 18.38f)
                curveToRelative(0.4f, 0.39f, 0.4f, 1.03f, 0.01f, 1.42f)
                close()
                moveTo(6.17f, 9f)
                lineTo(5f, 7.83f)
                verticalLineTo(9f)
                horizontalLineToRelative(1.17f)
                close()
                moveTo(13f, 9f)
                verticalLineTo(3f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                verticalLineToRelative(5.17f)
                lineToRelative(1.85f, 1.85f)
                curveToRelative(0.09f, -0.33f, 0.15f, -0.66f, 0.15f, -1.02f)
                close()
                moveTo(9f, 3f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                verticalLineToRelative(1.17f)
                lineToRelative(2f, 2f)
                verticalLineTo(3f)
                close()
            }
        }.build()
        return _NoMeals!!
    }

@Suppress("ObjectPropertyName")
private var _NoMeals: ImageVector? = null
