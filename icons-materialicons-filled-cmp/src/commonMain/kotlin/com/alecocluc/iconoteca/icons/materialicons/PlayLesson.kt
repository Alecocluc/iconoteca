package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.PlayLesson: ImageVector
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
                moveTo(7f, 11f)
                verticalLineTo(4f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(7f)
                lineTo(9.5f, 9.5f)
                lineTo(7f, 11f)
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
