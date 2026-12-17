package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CodeFs16: ImageVector
    get() {
        if (_CodeFs16 != null) {
            return _CodeFs16!!
        }
        _CodeFs16 = ImageVector.Builder(
            name = "CodeFs16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.5f, 3.75f)
                horizontalLineTo(6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(3.25f)
                verticalLineToRelative(2f)
                horizontalLineTo(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(3.25f)
                verticalLineToRelative(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.75f, -0.75f)
                close()
                moveToRelative(10.75f, 5f)
                horizontalLineToRelative(1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-1f)
                verticalLineTo(11f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-0.75f)
                horizontalLineToRelative(-1.5f)
                verticalLineTo(11f)
                curveToRelative(0f, 0.2f, -0.08f, 0.39f, -0.22f, 0.53f)
                arcToRelative(0.77f, 0.77f, 0f, false, true, -1.06f, 0f)
                arcToRelative(0.74f, 0.74f, 0f, false, true, -0.22f, -0.53f)
                verticalLineToRelative(-0.75f)
                horizontalLineTo(8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(0.75f)
                verticalLineToRelative(-1.5f)
                horizontalLineTo(8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(0.75f)
                verticalLineTo(5f)
                curveToRelative(0f, -0.2f, 0.08f, -0.39f, 0.22f, -0.53f)
                arcToRelative(0.77f, 0.77f, 0f, false, true, 1.06f, 0f)
                curveToRelative(0.14f, 0.14f, 0.22f, 0.33f, 0.22f, 0.53f)
                verticalLineToRelative(0.75f)
                horizontalLineToRelative(1.5f)
                verticalLineTo(5f)
                curveToRelative(0f, -0.2f, 0.08f, -0.39f, 0.22f, -0.53f)
                arcToRelative(0.77f, 0.77f, 0f, false, true, 1.06f, 0f)
                curveToRelative(0.14f, 0.14f, 0.22f, 0.33f, 0.22f, 0.53f)
                verticalLineToRelative(0.75f)
                horizontalLineToRelative(1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(1.5f)
                close()
                moveToRelative(-1.5f, 0f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(1.5f)
                close()
            }
        }.build()
        return _CodeFs16!!
    }

@Suppress("ObjectPropertyName")
private var _CodeFs16: ImageVector? = null
