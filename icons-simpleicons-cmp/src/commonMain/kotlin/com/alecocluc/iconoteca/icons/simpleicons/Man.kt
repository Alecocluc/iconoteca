package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Man: ImageVector
    get() {
        if (_Man != null) {
            return _Man!!
        }
        _Man = ImageVector.Builder(
            name = "Man",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.979f, 14.943f)
                horizontalLineToRelative(2.05f)
                lineTo(15.46f, 18.7f)
                horizontalLineToRelative(-2.054f)
                lineToRelative(-0.263f, -0.409f)
                horizontalLineToRelative(-2.278f)
                lineToRelative(-0.264f, 0.41f)
                horizontalLineTo(8.548f)
                close()
                moveToRelative(1.025f, 1.568f)
                lineToRelative(-0.458f, 0.711f)
                horizontalLineToRelative(0.916f)
                lineToRelative(-0.458f, -0.712f)
                close()
                moveTo(0f, 17.372f)
                curveTo(0f, 10.704f, 5.372f, 5.3f, 12f, 5.3f)
                reflectiveCurveToRelative(12f, 5.405f, 12f, 12.073f)
                curveToRelative(0f, 0.449f, -0.024f, 0.892f, -0.072f, 1.328f)
                horizontalLineTo(22.58f)
                curveToRelative(0.054f, -0.435f, 0.082f, -0.878f, 0.082f, -1.328f)
                curveToRelative(0f, -5.924f, -4.774f, -10.726f, -10.662f, -10.726f)
                curveToRelative(-5.889f, 0f, -10.661f, 4.802f, -10.661f, 10.726f)
                curveToRelative(0f, 0.45f, 0.027f, 0.893f, 0.08f, 1.328f)
                horizontalLineTo(0.073f)
                arcTo(12.254f, 12.274f, 0f, false, true, 0f, 17.372f)
                close()
                moveToRelative(2.237f, -2.43f)
                horizontalLineToRelative(1.83f)
                lineToRelative(1.22f, 1.228f)
                lineToRelative(1.22f, -1.227f)
                horizontalLineToRelative(1.831f)
                verticalLineTo(18.7f)
                horizontalLineTo(6.363f)
                verticalLineToRelative(-1.38f)
                lineToRelative(-1.075f, 1.082f)
                lineToRelative(-1.076f, -1.082f)
                verticalLineToRelative(1.38f)
                horizontalLineTo(2.237f)
                verticalLineToRelative(-3.757f)
                close()
                moveToRelative(13.42f, 0f)
                horizontalLineToRelative(1.927f)
                lineToRelative(2.17f, 1.62f)
                verticalLineToRelative(-1.62f)
                horizontalLineToRelative(1.975f)
                verticalLineTo(18.7f)
                horizontalLineToRelative(-1.942f)
                lineToRelative(-2.156f, -1.605f)
                verticalLineTo(18.7f)
                horizontalLineToRelative(-1.975f)
                close()
            }
        }.build()
        return _Man!!
    }

@Suppress("ObjectPropertyName")
private var _Man: ImageVector? = null
