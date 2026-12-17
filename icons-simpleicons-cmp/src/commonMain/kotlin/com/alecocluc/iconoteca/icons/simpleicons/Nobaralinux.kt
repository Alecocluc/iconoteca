package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Nobaralinux: ImageVector
    get() {
        if (_Nobaralinux != null) {
            return _Nobaralinux!!
        }
        _Nobaralinux = ImageVector.Builder(
            name = "Nobaralinux",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.808f, 11.808f)
                verticalLineToRelative(8.281f)
                arcToRelative(3.542f, 3.542f, 0f, false, true, -3.542f, 3.527f)
                horizontalLineToRelative(-0.46f)
                arcToRelative(3.543f, 3.543f, 0f, false, true, -3.083f, -3.513f)
                verticalLineToRelative(-7.282f)
                lineToRelative(3.543f, -1.013f)
                lineToRelative(-3.66f, -1.045f)
                arcToRelative(4.724f, 4.724f, 0f, false, false, -9.33f, 1.045f)
                verticalLineToRelative(2.362f)
                arcToRelative(2.362f, 2.362f, 0f, false, false, 2.362f, 2.362f)
                arcToRelative(3.543f, 3.543f, 0f, false, true, 3.543f, 3.542f)
                verticalLineTo(24f)
                arcToRelative(3.539f, 3.539f, 0f, false, false, -3.542f, -3.542f)
                arcToRelative(3.537f, 3.537f, 0f, false, false, -3.063f, 1.76f)
                arcToRelative(3.54f, 3.54f, 0f, false, true, -2.382f, 1.398f)
                horizontalLineToRelative(-0.46f)
                arcTo(3.542f, 3.542f, 0f, false, true, 0.192f, 20.09f)
                verticalLineTo(3.543f)
                arcToRelative(3.542f, 3.542f, 0f, false, true, 6.323f, -2.194f)
                arcTo(11.756f, 11.756f, 0f, false, true, 12f, 0f)
                curveToRelative(6.521f, 0f, 11.808f, 5.287f, 11.808f, 11.808f)
                close()
                moveToRelative(-9.446f, 0f)
                arcTo(2.359f, 2.359f, 0f, false, true, 12f, 14.17f)
                arcToRelative(2.362f, 2.362f, 0f, true, true, 2.362f, -2.362f)
                close()
            }
        }.build()
        return _Nobaralinux!!
    }

@Suppress("ObjectPropertyName")
private var _Nobaralinux: ImageVector? = null
