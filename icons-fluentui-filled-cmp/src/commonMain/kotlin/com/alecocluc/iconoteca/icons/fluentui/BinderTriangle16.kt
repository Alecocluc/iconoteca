package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BinderTriangle16: ImageVector
    get() {
        if (_BinderTriangle16 != null) {
            return _BinderTriangle16!!
        }
        _BinderTriangle16 = ImageVector.Builder(
            name = "BinderTriangle16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.75f, 1f)
                curveTo(2.78f, 1f, 2f, 1.78f, 2f, 2.75f)
                verticalLineTo(3f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(2f)
                verticalLineToRelative(0.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(0.86f)
                lineTo(11f, 4.19f)
                verticalLineTo(2.75f)
                curveTo(11f, 1.78f, 10.22f, 1f, 9.25f, 1f)
                horizontalLineToRelative(-5.5f)
                close()
                moveTo(5.5f, 4f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(8.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.89f, -0.32f)
                lineToRelative(-9f, 11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.39f, 0.82f)
                horizontalLineToRelative(7.75f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(3.5f)
                close()
                moveToRelative(-2.95f, 5.6f)
                curveToRelative(0.14f, -0.2f, 0.45f, -0.09f, 0.45f, 0.15f)
                verticalLineTo(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(9f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.2f, -0.4f)
                lineToRelative(2.25f, -3f)
                close()
            }
        }.build()
        return _BinderTriangle16!!
    }

@Suppress("ObjectPropertyName")
private var _BinderTriangle16: ImageVector? = null
