package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Face6: ImageVector
    get() {
        if (_Face6 != null) {
            return _Face6!!
        }
        _Face6 = ImageVector.Builder(
            name = "Face6",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(6.55f, 7.66f)
                arcTo(2.992f, 2.992f, 0f, false, true, 9.24f, 6f)
                horizontalLineToRelative(5.53f)
                curveToRelative(1.14f, 0f, 2.17f, 0.64f, 2.68f, 1.66f)
                curveToRelative(0.94f, 1.87f, 1.66f, 2.08f, 2.26f, 2.24f)
                curveTo(18.78f, 6.51f, 15.68f, 4f, 12f, 4f)
                reflectiveCurveTo(5.22f, 6.51f, 4.29f, 9.9f)
                curveToRelative(0.68f, -0.18f, 1.33f, -0.38f, 2.26f, -2.24f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
                reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
                reflectiveCurveTo(17.52f, 2f, 12f, 2f)
                close()
                moveToRelative(0f, 2f)
                curveToRelative(3.68f, 0f, 6.78f, 2.51f, 7.71f, 5.9f)
                curveToRelative(-0.6f, -0.16f, -1.33f, -0.37f, -2.26f, -2.24f)
                arcTo(2.992f, 2.992f, 0f, false, false, 14.76f, 6f)
                horizontalLineTo(9.24f)
                curveToRelative(-1.15f, 0f, -2.18f, 0.64f, -2.69f, 1.66f)
                curveToRelative(-0.93f, 1.86f, -1.58f, 2.06f, -2.26f, 2.24f)
                curveTo(5.22f, 6.51f, 8.32f, 4f, 12f, 4f)
                close()
                moveToRelative(0f, 16f)
                curveToRelative(-4.41f, 0f, -8f, -3.59f, -8f, -8f)
                verticalLineToRelative(-0.03f)
                curveToRelative(2.31f, -0.22f, 3.43f, -1.59f, 4.34f, -3.41f)
                curveToRelative(0.17f, -0.35f, 0.51f, -0.56f, 0.9f, -0.56f)
                horizontalLineToRelative(5.53f)
                curveToRelative(0.38f, 0f, 0.72f, 0.21f, 0.89f, 0.55f)
                curveToRelative(0.9f, 1.8f, 1.99f, 3.19f, 4.34f, 3.41f)
                verticalLineToRelative(0.03f)
                curveToRelative(0f, 4.42f, -3.59f, 8.01f, -8f, 8.01f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.75f, 13f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.75f, 13f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                close()
            }
        }.build()
        return _Face6!!
    }

@Suppress("ObjectPropertyName")
private var _Face6: ImageVector? = null
