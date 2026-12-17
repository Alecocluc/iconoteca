package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Indieweb: ImageVector
    get() {
        if (_Indieweb != null) {
            return _Indieweb!!
        }
        _Indieweb = ImageVector.Builder(
            name = "Indieweb",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.387f, 8.258f)
                arcTo(3.643f, 3.643f, 0f, false, true, 24f, 11.54f)
                horizontalLineToRelative(-3.613f)
                arcToRelative(0.35f, 0.35f, 0f, false, false, -0.348f, 0.348f)
                curveToRelative(0.009f, 0.182f, 0.13f, 0.32f, 0.312f, 0.346f)
                lineToRelative(0.036f, 0.002f)
                horizontalLineTo(24f)
                curveToRelative(-0.178f, 1.872f, -1.75f, 3.258f, -3.613f, 3.282f)
                arcToRelative(3.63f, 3.63f, 0f, true, true, 0f, -7.26f)
                moveToRelative(-9.938f, 0.247f)
                lineToRelative(3.359f, 7.237f)
                lineToRelative(3.39f, -7.237f)
                close()
                moveToRelative(-2.941f, 0f)
                lineToRelative(3.359f, 7.237f)
                lineToRelative(1.099f, -2.283f)
                lineToRelative(-2.338f, -4.954f)
                close()
                moveTo(0f, 11.083f)
                horizontalLineToRelative(6.78f)
                verticalLineToRelative(4.125f)
                horizontalLineTo(0f)
                close()
                moveToRelative(0f, -2.578f)
                horizontalLineToRelative(6.78f)
                verticalLineToRelative(1.897f)
                horizontalLineTo(0f)
                close()
            }
        }.build()
        return _Indieweb!!
    }

@Suppress("ObjectPropertyName")
private var _Indieweb: ImageVector? = null
