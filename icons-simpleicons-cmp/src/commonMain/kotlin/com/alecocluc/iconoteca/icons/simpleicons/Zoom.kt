package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Zoom: ImageVector
    get() {
        if (_Zoom != null) {
            return _Zoom!!
        }
        _Zoom = ImageVector.Builder(
            name = "Zoom",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.033f, 14.649f)
                horizontalLineTo(0.743f)
                arcToRelative(0.74f, 0.74f, 0f, false, true, -0.686f, -0.458f)
                arcToRelative(0.74f, 0.74f, 0f, false, true, 0.16f, -0.808f)
                lineTo(3.19f, 10.41f)
                horizontalLineTo(1.06f)
                arcTo(1.06f, 1.06f, 0f, false, true, 0f, 9.35f)
                horizontalLineToRelative(3.957f)
                curveToRelative(0.301f, 0f, 0.57f, 0.18f, 0.686f, 0.458f)
                arcToRelative(0.74f, 0.74f, 0f, false, true, -0.161f, 0.808f)
                lineTo(1.51f, 13.59f)
                horizontalLineToRelative(2.464f)
                curveToRelative(0.585f, 0f, 1.06f, 0.475f, 1.06f, 1.06f)
                close()
                moveTo(24f, 11.338f)
                curveToRelative(0f, -1.14f, -0.927f, -2.066f, -2.066f, -2.066f)
                curveToRelative(-0.61f, 0f, -1.158f, 0.265f, -1.537f, 0.686f)
                arcToRelative(2.061f, 2.061f, 0f, false, false, -1.536f, -0.686f)
                curveToRelative(-1.14f, 0f, -2.066f, 0.926f, -2.066f, 2.066f)
                verticalLineToRelative(3.311f)
                arcToRelative(1.06f, 1.06f, 0f, false, false, 1.06f, -1.06f)
                verticalLineToRelative(-2.251f)
                arcToRelative(1.004f, 1.004f, 0f, false, true, 2.013f, 0f)
                verticalLineToRelative(2.251f)
                curveToRelative(0f, 0.586f, 0.474f, 1.06f, 1.06f, 1.06f)
                verticalLineToRelative(-3.311f)
                arcToRelative(1.004f, 1.004f, 0f, false, true, 2.012f, 0f)
                verticalLineToRelative(2.251f)
                curveToRelative(0f, 0.586f, 0.475f, 1.06f, 1.06f, 1.06f)
                close()
                moveTo(16.265f, 12f)
                arcToRelative(2.728f, 2.728f, 0f, true, true, -5.457f, 0f)
                arcToRelative(2.728f, 2.728f, 0f, false, true, 5.457f, 0f)
                close()
                moveToRelative(-1.06f, 0f)
                arcToRelative(1.669f, 1.669f, 0f, true, false, -3.338f, 0f)
                arcToRelative(1.669f, 1.669f, 0f, false, false, 3.338f, 0f)
                close()
                moveToRelative(-4.82f, 0f)
                arcToRelative(2.728f, 2.728f, 0f, true, true, -5.458f, 0f)
                arcToRelative(2.728f, 2.728f, 0f, false, true, 5.457f, 0f)
                close()
                moveToRelative(-1.06f, 0f)
                arcToRelative(1.669f, 1.669f, 0f, true, false, -3.338f, 0f)
                arcToRelative(1.669f, 1.669f, 0f, false, false, 3.338f, 0f)
                close()
            }
        }.build()
        return _Zoom!!
    }

@Suppress("ObjectPropertyName")
private var _Zoom: ImageVector? = null
