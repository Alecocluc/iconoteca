package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Zerotier: ImageVector
    get() {
        if (_Zerotier != null) {
            return _Zerotier!!
        }
        _Zerotier = ImageVector.Builder(
            name = "Zerotier",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.01f, 0f)
                arcTo(3.999f, 3.999f, 0f, false, false, 0.014f, 4f)
                verticalLineToRelative(16f)
                curveToRelative(0f, 2.209f, 1.79f, 4f, 3.996f, 4f)
                horizontalLineToRelative(15.98f)
                arcToRelative(3.998f, 3.998f, 0f, false, false, 3.996f, -4f)
                verticalLineTo(4f)
                curveToRelative(0f, -2.209f, -1.79f, -4f, -3.996f, -4f)
                close()
                moveToRelative(-0.672f, 2.834f)
                horizontalLineToRelative(17.326f)
                arcToRelative(0.568f, 0.568f, 0f, true, true, 0f, 1.137f)
                horizontalLineToRelative(-8.129f)
                curveToRelative(0.021f, 0.059f, 0.033f, 0.123f, 0.033f, 0.19f)
                verticalLineToRelative(1.804f)
                arcTo(6.06f, 6.06f, 0f, false, true, 18.057f, 12f)
                curveToRelative(0f, 3.157f, -2.41f, 5.75f, -5.489f, 6.037f)
                verticalLineToRelative(2.56f)
                arcToRelative(0.568f, 0.568f, 0f, true, true, -1.136f, 0f)
                verticalLineToRelative(-2.56f)
                arcTo(6.061f, 6.061f, 0f, false, true, 5.943f, 12f)
                arcToRelative(6.06f, 6.06f, 0f, false, true, 5.489f, -6.035f)
                verticalLineTo(4.16f)
                curveToRelative(0f, -0.066f, 0.012f, -0.13f, 0.033f, -0.19f)
                horizontalLineTo(3.338f)
                arcToRelative(0.568f, 0.568f, 0f, true, true, 0f, -1.136f)
                close()
                moveToRelative(8.094f, 4.307f)
                arcTo(4.89f, 4.89f, 0f, false, false, 7.113f, 12f)
                arcToRelative(4.89f, 4.89f, 0f, false, false, 4.319f, 4.86f)
                close()
                moveToRelative(1.136f, 0f)
                verticalLineToRelative(9.718f)
                arcTo(4.892f, 4.892f, 0f, false, false, 16.888f, 12f)
                arcToRelative(4.892f, 4.892f, 0f, false, false, -4.32f, -4.86f)
                close()
            }
        }.build()
        return _Zerotier!!
    }

@Suppress("ObjectPropertyName")
private var _Zerotier: ImageVector? = null
