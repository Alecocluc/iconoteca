package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Cottage: ImageVector
    get() {
        if (_Cottage != null) {
            return _Cottage!!
        }
        _Cottage = ImageVector.Builder(
            name = "Cottage",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.39f, 12.19f)
                arcToRelative(0.992f, 0.992f, 0f, false, false, -0.19f, -1.4f)
                lineToRelative(-9.6f, -7.33f)
                curveToRelative(-0.36f, -0.27f, -0.86f, -0.27f, -1.21f, 0f)
                lineTo(6f, 7.58f)
                verticalLineTo(7f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                verticalLineToRelative(2.11f)
                lineToRelative(-2.21f, 1.68f)
                curveToRelative(-0.44f, 0.33f, -0.52f, 0.96f, -0.19f, 1.4f)
                curveToRelative(0.34f, 0.44f, 0.96f, 0.52f, 1.4f, 0.19f)
                lineToRelative(1f, -0.76f)
                verticalLineTo(20f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(6f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-8.38f)
                lineToRelative(0.99f, 0.76f)
                curveToRelative(0.44f, 0.34f, 1.07f, 0.25f, 1.4f, -0.19f)
                close()
                moveTo(5.27f, 5f)
                curveToRelative(-0.74f, 0f, -1.26f, -0.8f, -0.9f, -1.45f)
                curveTo(4.89f, 2.62f, 5.87f, 2f, 7f, 2f)
                curveToRelative(0.38f, 0f, 0.72f, -0.22f, 0.89f, -0.53f)
                curveToRelative(0.15f, -0.31f, 0.5f, -0.47f, 0.84f, -0.47f)
                curveToRelative(0.74f, 0f, 1.26f, 0.8f, 0.9f, 1.45f)
                curveTo(9.11f, 3.38f, 8.13f, 4f, 7f, 4f)
                curveToRelative(-0.38f, 0f, -0.72f, 0.22f, -0.89f, 0.53f)
                curveToRelative(-0.15f, 0.31f, -0.5f, 0.47f, -0.84f, 0.47f)
                close()
            }
        }.build()
        return _Cottage!!
    }

@Suppress("ObjectPropertyName")
private var _Cottage: ImageVector? = null
