package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Recommend: ImageVector
    get() {
        if (_Recommend != null) {
            return _Recommend!!
        }
        _Recommend = ImageVector.Builder(
            name = "Recommend",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
                reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
                reflectiveCurveTo(17.52f, 2f, 12f, 2f)
                close()
                moveToRelative(0f, 18f)
                curveToRelative(-4.41f, 0f, -8f, -3.59f, -8f, -8f)
                reflectiveCurveToRelative(3.59f, -8f, 8f, -8f)
                reflectiveCurveToRelative(8f, 3.59f, 8f, 8f)
                reflectiveCurveToRelative(-3.59f, 8f, -8f, 8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 10f)
                horizontalLineToRelative(-4.59f)
                lineToRelative(0.58f, -3.41f)
                verticalLineToRelative(-0.2f)
                curveToRelative(-0.01f, -0.26f, -0.12f, -0.51f, -0.3f, -0.7f)
                lineTo(12f, 5f)
                lineToRelative(-4.6f, 5f)
                curveToRelative(-0.27f, 0.26f, -0.42f, 0.62f, -0.4f, 1f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.56f, 0.03f, 1.08f, -0.29f, 1.3f, -0.8f)
                lineToRelative(2.1f, -4.9f)
                curveToRelative(0.08f, -0.15f, 0.12f, -0.33f, 0.1f, -0.5f)
                verticalLineTo(11f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                close()
            }
        }.build()
        return _Recommend!!
    }

@Suppress("ObjectPropertyName")
private var _Recommend: ImageVector? = null
