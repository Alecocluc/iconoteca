package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Cabin: ImageVector
    get() {
        if (_Cabin != null) {
            return _Cabin!!
        }
        _Cabin = ImageVector.Builder(
            name = "Cabin",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.37f, 3.55f)
                curveTo(4.89f, 2.62f, 5.87f, 2f, 7f, 2f)
                curveToRelative(0.38f, 0f, 0.72f, -0.22f, 0.89f, -0.53f)
                curveToRelative(0.15f, -0.31f, 0.5f, -0.47f, 0.84f, -0.47f)
                curveToRelative(0.74f, 0f, 1.26f, 0.8f, 0.9f, 1.45f)
                curveTo(9.11f, 3.38f, 8.13f, 4f, 7f, 4f)
                curveToRelative(-0.38f, 0f, -0.72f, 0.22f, -0.89f, 0.53f)
                curveToRelative(-0.15f, 0.31f, -0.5f, 0.47f, -0.84f, 0.47f)
                curveToRelative(-0.74f, 0f, -1.26f, -0.8f, -0.9f, -1.45f)
                close()
                moveToRelative(18.02f, 8.64f)
                curveToRelative(-0.34f, 0.44f, -0.96f, 0.52f, -1.4f, 0.19f)
                lineToRelative(-0.99f, -0.76f)
                verticalLineTo(20f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                horizontalLineTo(5f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-8.38f)
                lineToRelative(-0.99f, 0.76f)
                arcToRelative(0.992f, 0.992f, 0f, false, true, -1.4f, -0.19f)
                curveToRelative(-0.33f, -0.44f, -0.25f, -1.07f, 0.19f, -1.4f)
                lineTo(4f, 9.11f)
                verticalLineTo(7f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                verticalLineToRelative(0.58f)
                lineToRelative(5.39f, -4.12f)
                curveToRelative(0.36f, -0.27f, 0.86f, -0.27f, 1.21f, 0f)
                lineToRelative(9.6f, 7.33f)
                curveToRelative(0.44f, 0.34f, 0.53f, 0.97f, 0.19f, 1.4f)
                close()
                moveTo(10.06f, 7f)
                horizontalLineToRelative(3.89f)
                lineTo(12f, 5.52f)
                lineTo(10.06f, 7f)
                close()
                moveTo(6f, 10.1f)
                verticalLineToRelative(0.9f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-0.9f)
                lineTo(16.56f, 9f)
                horizontalLineTo(7.44f)
                lineTo(6f, 10.1f)
                close()
                moveTo(6f, 13f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(12f, 6f)
                verticalLineToRelative(-2f)
                horizontalLineTo(6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(12f)
                close()
            }
        }.build()
        return _Cabin!!
    }

@Suppress("ObjectPropertyName")
private var _Cabin: ImageVector? = null
