package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Troubleshoot: ImageVector
    get() {
        if (_Troubleshoot != null) {
            return _Troubleshoot!!
        }
        _Troubleshoot = ImageVector.Builder(
            name = "Troubleshoot",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21.29f, 19.88f)
                lineToRelative(-3.98f, -3.98f)
                arcToRelative(7.93f, 7.93f, 0f, false, false, 1.58f, -6.2f)
                curveToRelative(-0.54f, -3.41f, -3.33f, -6.14f, -6.75f, -6.62f)
                curveTo(7.57f, 2.44f, 3.61f, 5.69f, 3.07f, 10f)
                horizontalLineToRelative(2.02f)
                arcToRelative(6.01f, 6.01f, 0f, false, true, 6.85f, -4.93f)
                curveToRelative(2.61f, 0.4f, 4.7f, 2.57f, 5.02f, 5.2f)
                arcTo(6.011f, 6.011f, 0f, false, true, 11f, 17f)
                curveToRelative(-2.42f, 0f, -4.5f, -1.44f, -5.45f, -3.5f)
                horizontalLineTo(3.4f)
                curveTo(4.45f, 16.69f, 7.46f, 19f, 11f, 19f)
                curveToRelative(1.85f, 0f, 3.55f, -0.63f, 4.9f, -1.69f)
                lineToRelative(3.98f, 3.98f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(8.43f, 9.69f)
                lineToRelative(1.03f, 4.47f)
                curveToRelative(0.11f, 0.49f, 0.55f, 0.84f, 1.05f, 0.84f)
                curveToRelative(0.46f, 0f, 0.87f, -0.3f, 1.02f, -0.74f)
                lineToRelative(1.01f, -3.04f)
                lineToRelative(0.69f, 1.66f)
                curveToRelative(0.16f, 0.37f, 0.52f, 0.62f, 0.92f, 0.62f)
                horizontalLineToRelative(0.58f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                reflectiveCurveToRelative(-0.34f, -0.75f, -0.75f, -0.75f)
                horizontalLineToRelative(-0.23f)
                lineToRelative(-0.97f, -2.34f)
                curveToRelative(-0.17f, -0.4f, -0.56f, -0.66f, -1f, -0.66f)
                horizontalLineToRelative(-0.05f)
                curveToRelative(-0.46f, 0f, -0.87f, 0.3f, -1.02f, 0.74f)
                lineToRelative(-0.88f, 2.63f)
                lineToRelative(-1.04f, -4.54f)
                curveTo(9.43f, 7.35f, 8.99f, 7f, 8.49f, 7f)
                curveToRelative(-0.47f, 0f, -0.89f, 0.31f, -1.03f, 0.76f)
                lineTo(6.45f, 11f)
                horizontalLineToRelative(-4.7f)
                curveToRelative(-0.41f, 0f, -0.75f, 0.34f, -0.75f, 0.75f)
                reflectiveCurveToRelative(0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(5.07f)
                curveToRelative(0.44f, 0f, 0.82f, -0.28f, 0.95f, -0.7f)
                lineToRelative(0.66f, -2.11f)
                close()
            }
        }.build()
        return _Troubleshoot!!
    }

@Suppress("ObjectPropertyName")
private var _Troubleshoot: ImageVector? = null
