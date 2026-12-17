package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Rotate90DegreesCw: ImageVector
    get() {
        if (_Rotate90DegreesCw != null) {
            return _Rotate90DegreesCw!!
        }
        _Rotate90DegreesCw = ImageVector.Builder(
            name = "Rotate90DegreesCw",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.86f, 18.46f)
                curveToRelative(2.65f, 3.45f, 7.11f, 4.37f, 10.74f, 2.79f)
                curveToRelative(0.61f, -0.27f, 0.74f, -1.09f, 0.27f, -1.56f)
                lineToRelative(-0.05f, -0.05f)
                curveToRelative(-0.29f, -0.29f, -0.72f, -0.35f, -1.1f, -0.19f)
                curveToRelative(-2.96f, 1.24f, -6.59f, 0.37f, -8.58f, -2.62f)
                curveToRelative(-1.58f, -2.37f, -1.55f, -5.37f, 0.05f, -7.73f)
                curveTo(6.6f, 7.03f, 8.8f, 6.03f, 11f, 6.03f)
                verticalLineToRelative(1.76f)
                curveToRelative(0f, 0.45f, 0.54f, 0.67f, 0.86f, 0.36f)
                lineToRelative(2.79f, -2.79f)
                curveToRelative(0.2f, -0.2f, 0.2f, -0.51f, 0f, -0.71f)
                lineToRelative(-2.8f, -2.79f)
                arcToRelative(0.495f, 0.495f, 0f, false, false, -0.85f, 0.35f)
                verticalLineToRelative(1.8f)
                curveToRelative(-2.76f, 0f, -5.52f, 1.25f, -7.34f, 3.78f)
                curveToRelative(-2.28f, 3.17f, -2.2f, 7.58f, 0.2f, 10.67f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.7f, 7.71f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineToRelative(-4.59f, 4.58f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(4.59f, 4.59f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineToRelative(4.59f, -4.59f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                lineTo(17.7f, 7.71f)
                close()
            }
        }.build()
        return _Rotate90DegreesCw!!
    }

@Suppress("ObjectPropertyName")
private var _Rotate90DegreesCw: ImageVector? = null
