package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.InterpreterMode: ImageVector
    get() {
        if (_InterpreterMode != null) {
            return _InterpreterMode!!
        }
        _InterpreterMode = ImageVector.Builder(
            name = "InterpreterMode",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.5f, 16.5f)
                curveToRelative(-0.83f, 0f, -1.5f, -0.67f, -1.5f, -1.5f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(15f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                close()
                moveTo(20f, 20f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-1.54f)
                curveToRelative(1.69f, -0.24f, 3f, -1.7f, 3f, -3.46f)
                horizontalLineToRelative(-1f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                horizontalLineToRelative(-1f)
                curveToRelative(0f, 1.76f, 1.31f, 3.22f, 3f, 3.46f)
                verticalLineTo(20f)
                close()
                moveTo(9f, 12f)
                curveToRelative(-2.21f, 0f, -4f, -1.79f, -4f, -4f)
                arcToRelative(3.999f, 3.999f, 0f, false, true, 5.34f, -3.77f)
                arcTo(5.938f, 5.938f, 0f, false, false, 9f, 8f)
                curveToRelative(0f, 1.43f, 0.5f, 2.74f, 1.34f, 3.77f)
                curveToRelative(-0.42f, 0.15f, -0.87f, 0.23f, -1.34f, 0.23f)
                close()
                moveToRelative(-1.89f, 1.13f)
                arcTo(4.965f, 4.965f, 0f, false, false, 5f, 17.22f)
                verticalLineTo(20f)
                horizontalLineTo(1f)
                verticalLineToRelative(-2.78f)
                curveToRelative(0f, -1.12f, 0.61f, -2.15f, 1.61f, -2.66f)
                curveToRelative(1.24f, -0.64f, 2.76f, -1.19f, 4.5f, -1.43f)
                close()
                moveTo(11f, 8f)
                curveToRelative(0f, -2.21f, 1.79f, -4f, 4f, -4f)
                reflectiveCurveToRelative(4f, 1.79f, 4f, 4f)
                reflectiveCurveToRelative(-1.79f, 4f, -4f, 4f)
                reflectiveCurveToRelative(-4f, -1.79f, -4f, -4f)
                close()
                moveToRelative(7.32f, 12f)
                arcToRelative(4.997f, 4.997f, 0f, false, true, -2.82f, -4.5f)
                curveToRelative(0f, -0.89f, 0.23f, -1.73f, 0.64f, -2.45f)
                curveToRelative(-0.37f, -0.03f, -0.75f, -0.05f, -1.14f, -0.05f)
                curveToRelative(-2.53f, 0f, -4.71f, 0.7f, -6.39f, 1.56f)
                arcTo(2.97f, 2.97f, 0f, false, false, 7f, 17.22f)
                verticalLineTo(20f)
                horizontalLineToRelative(11.32f)
                close()
            }
        }.build()
        return _InterpreterMode!!
    }

@Suppress("ObjectPropertyName")
private var _InterpreterMode: ImageVector? = null
