package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Pix: ImageVector
    get() {
        if (_Pix != null) {
            return _Pix!!
        }
        _Pix = ImageVector.Builder(
            name = "Pix",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15.45f, 16.52f)
                lineToRelative(-3.01f, -3.01f)
                curveToRelative(-0.11f, -0.11f, -0.24f, -0.13f, -0.31f, -0.13f)
                reflectiveCurveToRelative(-0.2f, 0.02f, -0.31f, 0.13f)
                lineTo(8.8f, 16.53f)
                curveToRelative(-0.34f, 0.34f, -0.87f, 0.89f, -2.64f, 0.89f)
                lineToRelative(3.71f, 3.7f)
                arcToRelative(3f, 3f, 0f, false, false, 4.24f, 0f)
                lineToRelative(3.72f, -3.71f)
                curveToRelative(-0.91f, 0f, -1.67f, -0.18f, -2.38f, -0.89f)
                close()
                moveTo(8.8f, 7.47f)
                lineToRelative(3.02f, 3.02f)
                curveToRelative(0.08f, 0.08f, 0.2f, 0.13f, 0.31f, 0.13f)
                reflectiveCurveToRelative(0.23f, -0.05f, 0.31f, -0.13f)
                lineToRelative(2.99f, -2.99f)
                curveToRelative(0.71f, -0.74f, 1.52f, -0.91f, 2.43f, -0.91f)
                lineToRelative(-3.72f, -3.71f)
                arcToRelative(3f, 3f, 0f, false, false, -4.24f, 0f)
                lineToRelative(-3.71f, 3.7f)
                curveToRelative(1.76f, 0f, 2.3f, 0.58f, 2.61f, 0.89f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21.11f, 9.85f)
                lineToRelative(-2.25f, -2.26f)
                horizontalLineTo(17.6f)
                curveToRelative(-0.54f, 0f, -1.08f, 0.22f, -1.45f, 0.61f)
                lineToRelative(-3f, 3f)
                curveToRelative(-0.28f, 0.28f, -0.65f, 0.42f, -1.02f, 0.42f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.02f, -0.42f)
                lineTo(8.09f, 8.17f)
                curveToRelative(-0.38f, -0.38f, -0.9f, -0.6f, -1.45f, -0.6f)
                horizontalLineTo(5.17f)
                lineToRelative(-2.29f, 2.3f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, 4.24f)
                lineToRelative(2.29f, 2.3f)
                horizontalLineToRelative(1.48f)
                curveToRelative(0.54f, 0f, 1.06f, -0.22f, 1.45f, -0.6f)
                lineToRelative(3.02f, -3.02f)
                curveToRelative(0.28f, -0.28f, 0.65f, -0.42f, 1.02f, -0.42f)
                reflectiveCurveToRelative(0.74f, 0.14f, 1.02f, 0.42f)
                lineToRelative(3.01f, 3.01f)
                curveToRelative(0.38f, 0.38f, 0.9f, 0.6f, 1.45f, 0.6f)
                horizontalLineToRelative(1.26f)
                lineToRelative(2.25f, -2.26f)
                arcToRelative(3.042f, 3.042f, 0f, false, false, -0.02f, -4.29f)
                close()
            }
        }.build()
        return _Pix!!
    }

@Suppress("ObjectPropertyName")
private var _Pix: ImageVector? = null
