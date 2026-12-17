package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Brightness4: ImageVector
    get() {
        if (_Brightness4 != null) {
            return _Brightness4!!
        }
        _Brightness4 = ImageVector.Builder(
            name = "Brightness4",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.6f, 11.29f)
                lineTo(20f, 8.69f)
                verticalLineTo(5f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-3.69f)
                lineToRelative(-2.6f, -2.6f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineTo(8.69f, 4f)
                horizontalLineTo(5f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(3.69f)
                lineToRelative(-2.6f, 2.6f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineTo(4f, 15.3f)
                verticalLineTo(19f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(3.69f)
                lineToRelative(2.6f, 2.6f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineToRelative(2.6f, -2.6f)
                horizontalLineTo(19f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-3.69f)
                lineToRelative(2.6f, -2.6f)
                curveToRelative(0.39f, -0.39f, 0.39f, -1.03f, 0f, -1.42f)
                close()
                moveToRelative(-4.68f, 1.69f)
                arcToRelative(5.997f, 5.997f, 0f, false, true, -3.88f, 4.66f)
                curveToRelative(-1.21f, 0.43f, -2.41f, 0.45f, -3.5f, 0.18f)
                curveToRelative(-0.41f, -0.1f, -0.48f, -0.65f, -0.13f, -0.9f)
                curveTo(11.98f, 15.84f, 13f, 14.04f, 13f, 12f)
                reflectiveCurveToRelative(-1.02f, -3.84f, -2.58f, -4.92f)
                curveToRelative(-0.35f, -0.24f, -0.29f, -0.79f, 0.13f, -0.9f)
                curveToRelative(1.09f, -0.27f, 2.29f, -0.25f, 3.5f, 0.18f)
                curveToRelative(2.02f, 0.72f, 3.54f, 2.54f, 3.88f, 4.66f)
                curveToRelative(0.05f, 0.33f, 0.07f, 0.66f, 0.07f, 0.98f)
                curveToRelative(-0.01f, 0.32f, -0.03f, 0.65f, -0.08f, 0.98f)
                close()
            }
        }.build()
        return _Brightness4!!
    }

@Suppress("ObjectPropertyName")
private var _Brightness4: ImageVector? = null
