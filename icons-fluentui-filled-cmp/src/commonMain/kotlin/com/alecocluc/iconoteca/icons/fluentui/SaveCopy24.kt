package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SaveCopy24: ImageVector
    get() {
        if (_SaveCopy24 != null) {
            return _SaveCopy24!!
        }
        _SaveCopy24 = ImageVector.Builder(
            name = "SaveCopy24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.5f, 5.63f)
                curveToRelative(0.87f, 0.3f, 1.5f, 1.14f, 1.5f, 2.12f)
                verticalLineToRelative(10f)
                curveTo(22f, 20.1f, 20.1f, 22f, 17.75f, 22f)
                horizontalLineToRelative(-10f)
                curveToRelative(-0.98f, 0f, -1.82f, -0.63f, -2.12f, -1.5f)
                horizontalLineToRelative(12.12f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 2.75f, -2.75f)
                verticalLineTo(5.63f)
                close()
                moveTo(17.25f, 2f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 1.24f, -1.01f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-13f)
                curveTo(3.01f, 19.5f, 2f, 18.49f, 2f, 17.25f)
                verticalLineToRelative(-13f)
                curveTo(2f, 3.01f, 3f, 2f, 4.25f, 2f)
                horizontalLineToRelative(13f)
                close()
                moveToRelative(-6.5f, 4.75f)
                curveToRelative(-0.38f, 0f, -0.7f, 0.28f, -0.74f, 0.65f)
                lineToRelative(-0.01f, 0.1f)
                verticalLineTo(10f)
                horizontalLineTo(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, 1.5f)
                horizontalLineTo(10f)
                verticalLineTo(14f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0.1f)
                verticalLineToRelative(-2.6f)
                horizontalLineTo(14f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, -1.5f)
                horizontalLineToRelative(-2.6f)
                verticalLineTo(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _SaveCopy24!!
    }

@Suppress("ObjectPropertyName")
private var _SaveCopy24: ImageVector? = null
