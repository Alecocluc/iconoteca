package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.PlayLesson: ImageVector
    get() {
        if (_PlayLesson != null) {
            return _PlayLesson!!
        }
        _PlayLesson = ImageVector.Builder(
            name = "PlayLesson",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 4f)
                verticalLineToRelative(7f)
                lineTo(9.5f, 9.5f)
                lineTo(7f, 11f)
                verticalLineTo(4f)
                horizontalLineTo(5f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(6.29f)
                curveToRelative(-0.19f, -0.63f, -0.29f, -1.3f, -0.29f, -2f)
                curveToRelative(0f, -3.53f, 2.61f, -6.43f, 6f, -6.92f)
                verticalLineTo(4f)
                horizontalLineToRelative(-5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 20f)
                verticalLineTo(4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(7f)
                lineToRelative(2.5f, -1.5f)
                lineTo(12f, 11f)
                verticalLineTo(4f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(7.08f)
                curveToRelative(0.33f, -0.05f, 0.66f, -0.08f, 1f, -0.08f)
                reflectiveCurveToRelative(0.67f, 0.03f, 1f, 0.08f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(16f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(7.26f)
                curveToRelative(-0.42f, -0.6f, -0.75f, -1.28f, -0.97f, -2f)
                horizontalLineTo(5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 13f)
                curveToRelative(-2.76f, 0f, -5f, 2.24f, -5f, 5f)
                reflectiveCurveToRelative(2.24f, 5f, 5f, 5f)
                reflectiveCurveToRelative(5f, -2.24f, 5f, -5f)
                reflectiveCurveToRelative(-2.24f, -5f, -5f, -5f)
                close()
                moveToRelative(-1.25f, 7.5f)
                verticalLineToRelative(-5f)
                lineToRelative(4f, 2.5f)
                lineToRelative(-4f, 2.5f)
                close()
            }
        }.build()
        return _PlayLesson!!
    }

@Suppress("ObjectPropertyName")
private var _PlayLesson: ImageVector? = null
