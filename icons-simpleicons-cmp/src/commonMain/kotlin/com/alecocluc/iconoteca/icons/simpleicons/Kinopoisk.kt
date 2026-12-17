package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Kinopoisk: ImageVector
    get() {
        if (_Kinopoisk != null) {
            return _Kinopoisk!!
        }
        _Kinopoisk = ImageVector.Builder(
            name = "Kinopoisk",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.049f, 0f)
                curveTo(5.45f, 0f, 0.104f, 5.373f, 0.104f, 12f)
                reflectiveCurveTo(5.45f, 24f, 12.049f, 24f)
                curveToRelative(3.928f, 0f, 7.414f, -1.904f, 9.592f, -4.844f)
                lineToRelative(-9.803f, -5.174f)
                lineToRelative(6.256f, 6.418f)
                horizontalLineToRelative(-3.559f)
                lineToRelative(-4.373f, -6.086f)
                verticalLineTo(20.4f)
                horizontalLineToRelative(-2.89f)
                verticalLineTo(3.6f)
                horizontalLineToRelative(2.89f)
                verticalLineToRelative(6.095f)
                lineTo(14.535f, 3.6f)
                horizontalLineToRelative(3.559f)
                lineToRelative(-6.422f, 6.627f)
                lineToRelative(9.98f, -5.368f)
                curveTo(19.476f, 1.911f, 15.984f, 0f, 12.05f, 0f)
                close()
                moveToRelative(10.924f, 7.133f)
                lineToRelative(-9.994f, 4.027f)
                lineToRelative(10.917f, -0.713f)
                arcToRelative(11.963f, 11.963f, 0f, false, false, -0.923f, -3.314f)
                close()
                moveToRelative(-10.065f, 5.68f)
                lineToRelative(10.065f, 4.054f)
                curveToRelative(0.458f, -1.036f, 0.774f, -2.149f, 0.923f, -3.314f)
                lineToRelative(-10.988f, -0.74f)
                close()
            }
        }.build()
        return _Kinopoisk!!
    }

@Suppress("ObjectPropertyName")
private var _Kinopoisk: ImageVector? = null
