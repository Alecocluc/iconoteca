package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle828: ImageVector
    get() {
        if (_NumberCircle828 != null) {
            return _NumberCircle828!!
        }
        _NumberCircle828 = ImageVector.Builder(
            name = "NumberCircle828",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 3.5f)
                arcToRelative(10.5f, 10.5f, 0f, true, false, 0f, 21f)
                arcToRelative(10.5f, 10.5f, 0f, false, false, 0f, -21f)
                close()
                moveTo(2f, 14f)
                arcToRelative(12f, 12f, 0f, true, true, 24f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
                moveToRelative(12f, -5.5f)
                curveToRelative(1.44f, 0f, 2.5f, 1.06f, 2.5f, 2.25f)
                reflectiveCurveTo(15.44f, 13f, 14f, 13f)
                reflectiveCurveToRelative(-2.5f, -1.06f, -2.5f, -2.25f)
                reflectiveCurveTo(12.56f, 8.5f, 14f, 8.5f)
                close()
                moveToRelative(2.5f, 5.18f)
                curveToRelative(0.9f, -0.68f, 1.5f, -1.73f, 1.5f, -2.93f)
                curveTo(18f, 8.62f, 16.15f, 7f, 14f, 7f)
                reflectiveCurveToRelative(-4f, 1.62f, -4f, 3.75f)
                curveToRelative(0f, 1.2f, 0.6f, 2.25f, 1.5f, 2.93f)
                curveToRelative(-1.19f, 0.7f, -2f, 1.9f, -2f, 3.32f)
                curveToRelative(0f, 2.3f, 2.12f, 4f, 4.5f, 4f)
                reflectiveCurveToRelative(4.5f, -1.7f, 4.5f, -4f)
                curveToRelative(0f, -1.43f, -0.81f, -2.62f, -2f, -3.32f)
                close()
                moveToRelative(-2.5f, 0.82f)
                curveToRelative(1.76f, 0f, 3f, 1.22f, 3f, 2.5f)
                reflectiveCurveToRelative(-1.24f, 2.5f, -3f, 2.5f)
                reflectiveCurveToRelative(-3f, -1.22f, -3f, -2.5f)
                reflectiveCurveToRelative(1.24f, -2.5f, 3f, -2.5f)
                close()
            }
        }.build()
        return _NumberCircle828!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle828: ImageVector? = null
