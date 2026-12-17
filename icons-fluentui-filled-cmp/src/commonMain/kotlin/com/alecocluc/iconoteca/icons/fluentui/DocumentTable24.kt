package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentTable24: ImageVector
    get() {
        if (_DocumentTable24 != null) {
            return _DocumentTable24!!
        }
        _DocumentTable24 = ImageVector.Builder(
            name = "DocumentTable24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 13.25f)
                curveToRelative(0f, -0.14f, 0.11f, -0.25f, 0.25f, -0.25f)
                horizontalLineTo(10f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(-1.25f)
                close()
                moveToRelative(0f, 2.75f)
                horizontalLineTo(10f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(8.75f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.25f, -0.25f)
                verticalLineTo(16f)
                close()
                moveToRelative(7f, 1.25f)
                verticalLineTo(16f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(3.75f)
                curveToRelative(0.14f, 0f, 0.25f, -0.11f, 0.25f, -0.25f)
                close()
                moveToRelative(-4f, -4.25f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-1.25f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, -0.25f)
                horizontalLineTo(11.5f)
                close()
                moveToRelative(0.5f, -5f)
                verticalLineTo(2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(16f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(10f)
                horizontalLineToRelative(-6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                close()
                moveToRelative(-3.25f, 3.5f)
                horizontalLineToRelative(6.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-6.5f)
                curveTo(7.78f, 19f, 7f, 18.22f, 7f, 17.25f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                close()
                moveTo(13.5f, 8f)
                verticalLineTo(2.5f)
                lineToRelative(6f, 6f)
                horizontalLineTo(14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _DocumentTable24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentTable24: ImageVector? = null
