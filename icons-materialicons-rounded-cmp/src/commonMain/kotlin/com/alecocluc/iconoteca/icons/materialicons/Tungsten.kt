package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Tungsten: ImageVector
    get() {
        if (_Tungsten != null) {
            return _Tungsten!!
        }
        _Tungsten = ImageVector.Builder(
            name = "Tungsten",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 19f)
                curveToRelative(-0.56f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                close()
                moveToRelative(-6.01f, -1.91f)
                lineToRelative(-0.71f, 0.71f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, 1.41f)
                lineToRelative(0.71f, -0.71f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                curveToRelative(-0.38f, -0.38f, -1.02f, -0.38f, -1.41f, 0f)
                close()
                moveTo(5f, 12f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineTo(3f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(1f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                close()
                moveToRelative(16f, -1f)
                horizontalLineToRelative(-1f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(1f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                close()
                moveToRelative(-2.99f, 6.09f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, 1.41f)
                lineToRelative(0.71f, 0.71f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineToRelative(-0.71f, -0.71f)
                close()
                moveTo(15f, 8.02f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineToRelative(-2f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(3.02f)
                curveToRelative(-1.43f, 1.08f, -2.28f, 2.9f, -1.91f, 4.91f)
                curveToRelative(0.36f, 1.95f, 1.9f, 3.55f, 3.84f, 3.95f)
                curveTo(14.16f, 17.56f, 17f, 15.11f, 17f, 12f)
                curveToRelative(0f, -1.63f, -0.79f, -3.06f, -2f, -3.98f)
                close()
                moveToRelative(-2f, -0.92f)
                curveToRelative(-0.32f, -0.06f, -0.66f, -0.1f, -1f, -0.1f)
                reflectiveCurveToRelative(-0.68f, 0.04f, -1f, 0.1f)
                verticalLineTo(5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2.1f)
                close()
            }
        }.build()
        return _Tungsten!!
    }

@Suppress("ObjectPropertyName")
private var _Tungsten: ImageVector? = null
