package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.ElderlyWoman: ImageVector
    get() {
        if (_ElderlyWoman != null) {
            return _ElderlyWoman!!
        }
        _ElderlyWoman = ImageVector.Builder(
            name = "ElderlyWoman",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.5f, 11f)
                curveToRelative(-1.56f, 0f, -2.92f, -0.9f, -3.58f, -2.21f)
                lineToRelative(-0.79f, -1.67f)
                curveTo(14.12f, 7.1f, 13.63f, 6f, 12.34f, 6f)
                curveTo(8.72f, 6f, 6f, 16.69f, 6f, 19f)
                horizontalLineToRelative(2.5f)
                lineToRelative(-2.1f, 2.8f)
                lineTo(8f, 23f)
                lineToRelative(3f, -4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-4.03f)
                lineTo(13f, 13f)
                lineToRelative(0.49f, -2.71f)
                arcTo(6.02f, 6.02f, 0f, false, false, 17f, 12.81f)
                verticalLineToRelative(0.69f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                reflectiveCurveToRelative(0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(23f)
                horizontalLineToRelative(1f)
                verticalLineTo(12.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
                moveToRelative(-6.9f, -8.09f)
                curveToRelative(-0.06f, 0.19f, -0.1f, 0.38f, -0.1f, 0.59f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                curveToRelative(-0.21f, 0f, -0.4f, 0.04f, -0.59f, 0.1f)
                curveToRelative(-0.15f, -0.35f, -0.5f, -0.6f, -0.91f, -0.6f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                curveToRelative(0f, 0.41f, 0.25f, 0.76f, 0.6f, 0.91f)
                close()
            }
        }.build()
        return _ElderlyWoman!!
    }

@Suppress("ObjectPropertyName")
private var _ElderlyWoman: ImageVector? = null
