package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.PlayLesson: ImageVector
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
            ) {
                moveTo(18f, 11f)
                curveToRelative(0.34f, 0f, 0.67f, 0.03f, 1f, 0.08f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(16f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(7.26f)
                arcTo(6.995f, 6.995f, 0f, false, true, 18f, 11f)
                close()
                moveToRelative(-10.24f, -0.45f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.76f, -0.43f)
                verticalLineTo(4f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(6.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.76f, 0.43f)
                lineTo(9.5f, 9.5f)
                lineToRelative(-1.74f, 1.05f)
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
                moveToRelative(-1.25f, 6.6f)
                verticalLineToRelative(-3.2f)
                curveToRelative(0f, -0.39f, 0.43f, -0.63f, 0.76f, -0.42f)
                lineToRelative(2.56f, 1.6f)
                curveToRelative(0.31f, 0.2f, 0.31f, 0.65f, 0f, 0.85f)
                lineToRelative(-2.56f, 1.6f)
                curveToRelative(-0.33f, 0.2f, -0.76f, -0.04f, -0.76f, -0.43f)
                close()
            }
        }.build()
        return _PlayLesson!!
    }

@Suppress("ObjectPropertyName")
private var _PlayLesson: ImageVector? = null
