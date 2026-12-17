package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Transgender: ImageVector
    get() {
        if (_Transgender != null) {
            return _Transgender!!
        }
        _Transgender = ImageVector.Builder(
            name = "Transgender",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 8f)
                curveToRelative(1.93f, 0f, 3.5f, 1.57f, 3.5f, 3.5f)
                reflectiveCurveTo(13.93f, 15f, 12f, 15f)
                reflectiveCurveToRelative(-3.5f, -1.57f, -3.5f, -3.5f)
                reflectiveCurveTo(10.07f, 8f, 12f, 8f)
                close()
                moveToRelative(4.53f, 0.38f)
                lineToRelative(3.97f, -3.96f)
                verticalLineTo(7f)
                horizontalLineToRelative(2f)
                verticalLineTo(1f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2.58f)
                lineToRelative(-3.97f, 3.97f)
                curveTo(14.23f, 6.36f, 13.16f, 6f, 12f, 6f)
                reflectiveCurveToRelative(-2.23f, 0.36f, -3.11f, 0.97f)
                lineToRelative(-0.65f, -0.65f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(-1.41f, -1.42f)
                lineTo(6.82f, 4.9f)
                lineTo(4.92f, 3f)
                horizontalLineTo(7.5f)
                verticalLineTo(1f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(2f)
                verticalLineTo(4.42f)
                lineToRelative(1.91f, 1.9f)
                lineToRelative(-1.42f, 1.42f)
                lineTo(5.4f, 9.15f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(0.65f, 0.65f)
                curveToRelative(-0.6f, 0.88f, -0.96f, 1.95f, -0.96f, 3.11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 4.5f, 5.41f)
                verticalLineTo(19f)
                horizontalLineTo(9f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2.09f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 3.53f, -8.53f)
                close()
            }
        }.build()
        return _Transgender!!
    }

@Suppress("ObjectPropertyName")
private var _Transgender: ImageVector? = null
