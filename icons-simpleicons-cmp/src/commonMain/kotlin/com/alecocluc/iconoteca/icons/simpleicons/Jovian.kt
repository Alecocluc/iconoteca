package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Jovian: ImageVector
    get() {
        if (_Jovian != null) {
            return _Jovian!!
        }
        _Jovian = ImageVector.Builder(
            name = "Jovian",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.25f, 1.65f)
                curveTo(20.25f, 0.74f, 19.51f, 0f, 18.6f, 0f)
                horizontalLineTo(5.4f)
                curveToRelative(-0.91f, 0f, -1.65f, 0.74f, -1.65f, 1.65f)
                verticalLineToRelative(20.7f)
                curveToRelative(0f, 0.91f, 0.74f, 1.65f, 1.65f, 1.65f)
                horizontalLineToRelative(13.2f)
                curveToRelative(0.91f, 0f, 1.65f, -0.74f, 1.65f, -1.65f)
                verticalLineTo(1.65f)
                close()
                moveToRelative(-5.275f, 4.341f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
                moveToRelative(0.04f, 9.018f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
                moveToRelative(-6.015f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
            }
        }.build()
        return _Jovian!!
    }

@Suppress("ObjectPropertyName")
private var _Jovian: ImageVector? = null
