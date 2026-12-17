package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Nodebb: ImageVector
    get() {
        if (_Nodebb != null) {
            return _Nodebb!!
        }
        _Nodebb = ImageVector.Builder(
            name = "Nodebb",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.908f, 4.263f)
                curveToRelative(-3.439f, 0f, -5.4f, 1.68f, -5.4f, 4.156f)
                curveToRelative(0f, 1.525f, 0.793f, 2.763f, 2.093f, 3.316f)
                curveTo(1.014f, 12.265f, 0f, 13.569f, 0f, 15.36f)
                curveToRelative(0f, 2.675f, 1.984f, 4.377f, 5.6f, 4.377f)
                horizontalLineToRelative(6.053f)
                curveToRelative(0f, -1.269f, 0.03f, -2.557f, 0.031f, -4.44f)
                verticalLineTo(4.263f)
                close()
                moveToRelative(6.408f, 0f)
                verticalLineToRelative(11.034f)
                curveToRelative(0.001f, 1.883f, 0.031f, 3.171f, 0.031f, 4.44f)
                horizontalLineTo(18.4f)
                curveToRelative(3.616f, 0f, 5.6f, -1.702f, 5.6f, -4.377f)
                curveToRelative(0f, -1.79f, -1.014f, -3.095f, -2.601f, -3.625f)
                curveToRelative(1.3f, -0.553f, 2.094f, -1.79f, 2.094f, -3.316f)
                curveToRelative(0f, -2.476f, -1.962f, -4.156f, -5.401f, -4.156f)
                close()
                moveTo(6.085f, 6.74f)
                horizontalLineToRelative(2.513f)
                verticalLineToRelative(3.935f)
                horizontalLineTo(6.085f)
                curveToRelative(-1.61f, 0f, -2.447f, -0.73f, -2.447f, -1.968f)
                reflectiveCurveTo(4.475f, 6.74f, 6.085f, 6.74f)
                close()
                moveToRelative(9.317f, 0f)
                horizontalLineToRelative(2.513f)
                curveToRelative(1.61f, 0f, 2.447f, 0.73f, 2.447f, 1.967f)
                curveToRelative(0f, 1.238f, -0.837f, 1.968f, -2.447f, 1.968f)
                horizontalLineToRelative(-2.513f)
                close()
                moveToRelative(-9.56f, 6.366f)
                horizontalLineToRelative(2.734f)
                verticalLineToRelative(1.923f)
                curveToRelative(0f, 1.68f, -0.375f, 2.233f, -1.521f, 2.233f)
                horizontalLineTo(5.622f)
                curveToRelative(-1.654f, 0f, -2.492f, -0.707f, -2.492f, -2.122f)
                curveToRelative(0f, -1.348f, 0.904f, -2.034f, 2.712f, -2.034f)
                close()
                moveToRelative(9.582f, 0f)
                horizontalLineToRelative(2.734f)
                curveToRelative(1.808f, 0f, 2.712f, 0.686f, 2.712f, 2.034f)
                curveToRelative(0f, 1.415f, -0.838f, 2.122f, -2.492f, 2.122f)
                horizontalLineToRelative(-1.433f)
                curveToRelative(-1.146f, 0f, -1.52f, -0.553f, -1.52f, -2.233f)
                close()
            }
        }.build()
        return _Nodebb!!
    }

@Suppress("ObjectPropertyName")
private var _Nodebb: ImageVector? = null
