package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BinderTriangle16: ImageVector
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
                moveTo(3f, 2.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(2.66f)
                lineToRelative(1f, -1.22f)
                verticalLineTo(2.75f)
                curveTo(11f, 1.78f, 10.22f, 1f, 9.25f, 1f)
                horizontalLineToRelative(-5.5f)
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
                lineToRelative(0.82f, -1f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(10f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(3f)
                verticalLineTo(7f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(3f)
                verticalLineTo(4f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(3f)
                verticalLineToRelative(-0.25f)
                close()
                moveToRelative(10.67f, 0.28f)
                curveToRelative(0.2f, 0.07f, 0.33f, 0.26f, 0.33f, 0.47f)
                verticalLineToRelative(9.75f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.39f, -0.82f)
                lineToRelative(9f, -11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.56f, -0.15f)
                close()
                moveTo(5.56f, 14f)
                horizontalLineToRelative(6.69f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(4.9f)
                lineTo(5.56f, 14f)
                close()
                moveTo(5f, 4.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(6.5f, 4.75f)
                curveToRelative(0f, -0.24f, -0.3f, -0.34f, -0.45f, -0.15f)
                lineToRelative(-2.25f, 3f)
                curveToRelative(-0.12f, 0.16f, 0f, 0.4f, 0.2f, 0.4f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(9.25f)
                close()
            }
        }.build()
        return _BinderTriangle16!!
    }

@Suppress("ObjectPropertyName")
private var _BinderTriangle16: ImageVector? = null
