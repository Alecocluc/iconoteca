package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Bunq: ImageVector
    get() {
        if (_Bunq != null) {
            return _Bunq!!
        }
        _Bunq = ImageVector.Builder(
            name = "Bunq",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.414f, 14.62f)
                horizontalLineToRelative(1.103f)
                verticalLineToRelative(-2.896f)
                arcToRelative(2.484f, 2.484f, 0f, false, false, -2.483f, -2.483f)
                arcToRelative(2.484f, 2.484f, 0f, false, false, -2.482f, 2.483f)
                verticalLineToRelative(2.897f)
                horizontalLineToRelative(1.103f)
                verticalLineToRelative(-2.897f)
                curveToRelative(0f, -0.837f, 0.618f, -1.517f, 1.38f, -1.517f)
                curveToRelative(0.76f, 0f, 1.379f, 0.68f, 1.379f, 1.517f)
                close()
                moveToRelative(-6.07f, -5.24f)
                horizontalLineToRelative(1.104f)
                verticalLineToRelative(2.896f)
                arcToRelative(2.484f, 2.484f, 0f, false, true, -2.482f, 2.483f)
                arcToRelative(2.484f, 2.484f, 0f, false, true, -2.483f, -2.483f)
                verticalLineTo(9.379f)
                horizontalLineToRelative(1.103f)
                verticalLineToRelative(2.897f)
                curveToRelative(0f, 0.837f, 0.618f, 1.517f, 1.38f, 1.517f)
                curveToRelative(0.76f, 0f, 1.379f, -0.68f, 1.379f, -1.517f)
                close()
                moveTo(0f, 7.034f)
                verticalLineTo(12f)
                curveToRelative(0f, 0.046f, 0.001f, 0.093f, 0.004f, 0.139f)
                horizontalLineTo(0f)
                verticalLineToRelative(2.482f)
                horizontalLineToRelative(0.965f)
                lineToRelative(0.055f, -0.48f)
                arcTo(2.76f, 2.76f, 0f, false, false, 5.518f, 12f)
                arcToRelative(2.76f, 2.76f, 0f, false, false, -4.414f, -2.208f)
                verticalLineTo(7.035f)
                close()
                moveToRelative(2.69f, 3.172f)
                curveToRelative(0.951f, 0f, 1.724f, 0.803f, 1.724f, 1.793f)
                curveToRelative(0f, 0.99f, -0.773f, 1.793f, -1.725f, 1.793f)
                curveToRelative(-0.951f, 0f, -1.724f, -0.803f, -1.724f, -1.793f)
                curveToRelative(0f, -0.99f, 0.773f, -1.793f, 1.724f, -1.793f)
                close()
                moveToRelative(18.552f, -0.965f)
                arcTo(2.76f, 2.76f, 0f, false, false, 18.482f, 12f)
                arcToRelative(2.76f, 2.76f, 0f, false, false, 4.414f, 2.207f)
                verticalLineToRelative(2.758f)
                horizontalLineTo(24f)
                verticalLineTo(12f)
                arcToRelative(2.15f, 2.15f, 0f, false, false, -0.004f, -0.139f)
                horizontalLineTo(24f)
                verticalLineTo(9.38f)
                horizontalLineToRelative(-0.965f)
                lineToRelative(-0.055f, 0.48f)
                arcToRelative(2.741f, 2.741f, 0f, false, false, -1.738f, -0.617f)
                close()
                moveToRelative(0.069f, 0.965f)
                curveToRelative(0.951f, 0f, 1.724f, 0.803f, 1.724f, 1.793f)
                curveToRelative(0f, 0.99f, -0.773f, 1.793f, -1.724f, 1.793f)
                curveToRelative(-0.952f, 0f, -1.725f, -0.803f, -1.725f, -1.793f)
                curveToRelative(0f, -0.99f, 0.773f, -1.793f, 1.725f, -1.793f)
                close()
            }
        }.build()
        return _Bunq!!
    }

@Suppress("ObjectPropertyName")
private var _Bunq: ImageVector? = null
