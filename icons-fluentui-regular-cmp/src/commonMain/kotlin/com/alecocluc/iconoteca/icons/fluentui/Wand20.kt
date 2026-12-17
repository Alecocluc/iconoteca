package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Wand20: ImageVector
    get() {
        if (_Wand20 != null) {
            return _Wand20!!
        }
        _Wand20 = ImageVector.Builder(
            name = "Wand20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.5f, 2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(3f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(17f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(4f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                horizontalLineToRelative(0.5f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(-10f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(5f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(5f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(6f)
                horizontalLineToRelative(0.5f)
                close()
                moveToRelative(9f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(15f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(0.5f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineTo(15f)
                horizontalLineToRelative(0.5f)
                close()
                moveToRelative(-2.07f, -8.43f)
                arcToRelative(1.91f, 1.91f, 0f, false, false, -2.7f, 0f)
                lineToRelative(-8.17f, 8.16f)
                arcToRelative(1.91f, 1.91f, 0f, true, false, 2.7f, 2.7f)
                lineToRelative(8.17f, -8.16f)
                curveToRelative(0.75f, -0.74f, 0.75f, -1.96f, 0f, -2.7f)
                close()
                moveToRelative(-2f, 0.7f)
                arcToRelative(0.91f, 0.91f, 0f, false, true, 1.3f, 1.3f)
                lineToRelative(-0.48f, 0.47f)
                lineToRelative(-1.3f, -1.29f)
                lineToRelative(0.48f, -0.48f)
                close()
                moveToRelative(-1.18f, 1.19f)
                lineToRelative(1.3f, 1.29f)
                lineToRelative(-6.99f, 6.98f)
                arcToRelative(0.91f, 0.91f, 0f, false, true, -1.3f, -1.29f)
                lineToRelative(6.99f, -6.98f)
                close()
            }
        }.build()
        return _Wand20!!
    }

@Suppress("ObjectPropertyName")
private var _Wand20: ImageVector? = null
