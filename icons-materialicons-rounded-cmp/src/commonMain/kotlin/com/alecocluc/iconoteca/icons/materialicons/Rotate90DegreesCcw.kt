package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Rotate90DegreesCcw: ImageVector
    get() {
        if (_Rotate90DegreesCcw != null) {
            return _Rotate90DegreesCcw!!
        }
        _Rotate90DegreesCcw = ImageVector.Builder(
            name = "Rotate90DegreesCcw",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(5.93f, 7.83f)
                lineToRelative(-3.65f, 3.66f)
                curveToRelative(-0.78f, 0.78f, -0.78f, 2.05f, 0f, 2.83f)
                lineToRelative(3.66f, 3.66f)
                curveToRelative(0.78f, 0.78f, 2.05f, 0.78f, 2.83f, 0f)
                lineToRelative(3.66f, -3.65f)
                curveToRelative(0.78f, -0.78f, 0.78f, -2.05f, 0f, -2.83f)
                lineTo(8.76f, 7.82f)
                curveToRelative(-0.79f, -0.78f, -2.05f, -0.78f, -2.83f, 0.01f)
                close()
                moveTo(4.4f, 12.19f)
                lineToRelative(2.25f, -2.25f)
                curveToRelative(0.39f, -0.39f, 1.02f, -0.39f, 1.42f, 0f)
                lineToRelative(2.24f, 2.24f)
                curveToRelative(0.39f, 0.39f, 0.39f, 1.02f, 0f, 1.41f)
                lineToRelative(-2.25f, 2.25f)
                curveToRelative(-0.39f, 0.39f, -1.02f, 0.39f, -1.42f, 0f)
                lineTo(4.4f, 13.61f)
                curveToRelative(-0.39f, -0.39f, -0.39f, -1.03f, 0f, -1.42f)
                close()
                moveToRelative(14.96f, -5.55f)
                arcTo(8.95f, 8.95f, 0f, false, false, 13f, 4f)
                verticalLineToRelative(-0.83f)
                curveToRelative(0f, -0.89f, -1.08f, -1.34f, -1.71f, -0.71f)
                lineTo(9.47f, 4.29f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(1.83f, 1.83f)
                curveToRelative(0.62f, 0.63f, 1.7f, 0.19f, 1.7f, -0.7f)
                verticalLineTo(6f)
                curveToRelative(2.02f, 0f, 4.03f, 0.86f, 5.45f, 2.61f)
                curveToRelative(2.05f, 2.52f, 2.05f, 6.27f, 0f, 8.79f)
                arcToRelative(6.985f, 6.985f, 0f, false, true, -7.74f, 2.21f)
                arcToRelative(0.998f, 0.998f, 0f, false, false, -1.02f, 0.26f)
                curveToRelative(-0.5f, 0.5f, -0.34f, 1.39f, 0.34f, 1.62f)
                arcToRelative(8.95f, 8.95f, 0f, false, false, 9.33f, -2.13f)
                arcToRelative(8.98f, 8.98f, 0f, false, false, 0f, -12.72f)
                close()
            }
        }.build()
        return _Rotate90DegreesCcw!!
    }

@Suppress("ObjectPropertyName")
private var _Rotate90DegreesCcw: ImageVector? = null
