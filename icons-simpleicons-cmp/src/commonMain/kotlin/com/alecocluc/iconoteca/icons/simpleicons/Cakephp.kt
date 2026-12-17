package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Cakephp: ImageVector
    get() {
        if (_Cakephp != null) {
            return _Cakephp!!
        }
        _Cakephp = ImageVector.Builder(
            name = "Cakephp",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 13.875f)
                verticalLineToRelative(3.745f)
                curveToRelative(0f, 2.067f, 5.37f, 3.743f, 12f, 3.743f)
                verticalLineTo(17.62f)
                curveToRelative(-6.63f, 0f, -12f, -1.68f, -12f, -3.743f)
                verticalLineToRelative(-0.002f)
                close()
                moveToRelative(21.384f, 2.333f)
                lineTo(12f, 13.875f)
                verticalLineToRelative(3.745f)
                lineToRelative(9.384f, 2.333f)
                curveTo(23.02f, 19.313f, 24f, 18.503f, 24f, 17.62f)
                verticalLineToRelative(-3.745f)
                curveToRelative(0f, 0.882f, -0.98f, 1.692f, -2.616f, 2.333f)
                close()
                moveTo(12f, 10.133f)
                verticalLineToRelative(3.742f)
                curveToRelative(-6.627f, 0f, -12f, -1.677f, -12f, -3.744f)
                verticalLineTo(6.38f)
                curveToRelative(0f, -2.064f, 5.37f, -3.743f, 12f, -3.743f)
                curveToRelative(6.625f, 0f, 12f, 1.68f, 12f, 3.744f)
                verticalLineToRelative(3.75f)
                curveToRelative(0f, 0.883f, -0.98f, 1.69f, -2.616f, 2.334f)
                lineTo(12f, 10.13f)
                verticalLineToRelative(0.003f)
                close()
            }
        }.build()
        return _Cakephp!!
    }

@Suppress("ObjectPropertyName")
private var _Cakephp: ImageVector? = null
