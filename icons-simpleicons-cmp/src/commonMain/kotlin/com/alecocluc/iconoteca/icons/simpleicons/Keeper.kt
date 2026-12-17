package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Keeper: ImageVector
    get() {
        if (_Keeper != null) {
            return _Keeper!!
        }
        _Keeper = ImageVector.Builder(
            name = "Keeper",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.373f, 0f, 0f, 5.373f, 0f, 12f)
                reflectiveCurveToRelative(5.373f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.373f, 12f, -12f)
                reflectiveCurveTo(18.627f, 0f, 12f, 0f)
                close()
                moveToRelative(1.365f, 1.788f)
                lineToRelative(1.854f, 0.472f)
                verticalLineToRelative(2.597f)
                lineToRelative(2.073f, -1.704f)
                lineToRelative(1.537f, 1.135f)
                lineToRelative(-3.949f, 3.247f)
                lineToRelative(-1.515f, -0.008f)
                close()
                moveToRelative(-9.067f, 15.54f)
                lineTo(2.445f, 15.75f)
                verticalLineTo(8.7f)
                lineTo(4.298f, 7f)
                close()
                moveToRelative(3.631f, 2.22f)
                lineTo(6.076f, 21.16f)
                verticalLineTo(3f)
                lineToRelative(1.853f, 1.614f)
                close()
                moveToRelative(9.363f, 1.555f)
                lineToRelative(-2.073f, -1.705f)
                verticalLineToRelative(2.597f)
                lineToRelative(-1.854f, 0.473f)
                verticalLineToRelative(-5.74f)
                lineToRelative(1.515f, -0.007f)
                lineToRelative(3.95f, 3.246f)
                close()
                moveToRelative(2.733f, -2.473f)
                lineToRelative(-4.604f, -3.674f)
                horizontalLineToRelative(-3.826f)
                verticalLineToRelative(7.512f)
                horizontalLineTo(9.742f)
                verticalLineToRelative(-9.365f)
                horizontalLineToRelative(6.329f)
                lineToRelative(5.11f, 4.078f)
                close()
                moveToRelative(2.62f, -8.329f)
                lineToRelative(-2.059f, 1.7f)
                lineToRelative(2.059f, 1.698f)
                lineToRelative(-1.181f, 1.431f)
                lineTo(17.67f, 12f)
                lineToRelative(3.793f, -3.13f)
                close()
                moveToRelative(-6.574f, 0.6f)
                horizontalLineTo(9.742f)
                verticalLineTo(1.534f)
                horizontalLineToRelative(1.853f)
                verticalLineToRelative(7.512f)
                horizontalLineToRelative(3.826f)
                lineToRelative(4.604f, -3.674f)
                lineToRelative(1.156f, 1.449f)
                close()
            }
        }.build()
        return _Keeper!!
    }

@Suppress("ObjectPropertyName")
private var _Keeper: ImageVector? = null
