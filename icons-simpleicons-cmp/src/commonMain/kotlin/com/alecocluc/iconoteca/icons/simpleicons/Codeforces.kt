package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Codeforces: ImageVector
    get() {
        if (_Codeforces != null) {
            return _Codeforces!!
        }
        _Codeforces = ImageVector.Builder(
            name = "Codeforces",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 7.5f)
                curveTo(5.328f, 7.5f, 6f, 8.172f, 6f, 9f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 0.828f, -0.672f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-3f)
                curveTo(0.673f, 21f, 0f, 20.328f, 0f, 19.5f)
                verticalLineTo(9f)
                curveToRelative(0f, -0.828f, 0.673f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(9f, -4.5f)
                curveToRelative(0.828f, 0f, 1.5f, 0.672f, 1.5f, 1.5f)
                verticalLineToRelative(15f)
                curveToRelative(0f, 0.828f, -0.672f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-3f)
                curveToRelative(-0.827f, 0f, -1.5f, -0.672f, -1.5f, -1.5f)
                verticalLineToRelative(-15f)
                curveToRelative(0f, -0.828f, 0.673f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(9f, 7.5f)
                curveToRelative(0.828f, 0f, 1.5f, 0.672f, 1.5f, 1.5f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.828f, -0.672f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-3f)
                curveToRelative(-0.828f, 0f, -1.5f, -0.672f, -1.5f, -1.5f)
                verticalLineTo(12f)
                curveToRelative(0f, -0.828f, 0.672f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(3f)
                close()
            }
        }.build()
        return _Codeforces!!
    }

@Suppress("ObjectPropertyName")
private var _Codeforces: ImageVector? = null
