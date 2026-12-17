package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BinderTriangle24: ImageVector
    get() {
        if (_BinderTriangle24 != null) {
            return _BinderTriangle24!!
        }
        _BinderTriangle24 = ImageVector.Builder(
            name = "BinderTriangle24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 2f)
                curveTo(4.01f, 2f, 3f, 3f, 3f, 4.25f)
                verticalLineTo(5f)
                horizontalLineToRelative(-0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(3f)
                verticalLineToRelative(3.25f)
                horizontalLineToRelative(-0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(3f)
                verticalLineToRelative(3.25f)
                horizontalLineToRelative(-0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(3f)
                verticalLineToRelative(0.75f)
                curveTo(3f, 17.99f, 4f, 19f, 5.25f, 19f)
                horizontalLineToRelative(1.78f)
                lineTo(17f, 6.55f)
                verticalLineToRelative(-2.3f)
                curveTo(17f, 3.01f, 16f, 2f, 14.75f, 2f)
                horizontalLineToRelative(-9.5f)
                close()
                moveToRelative(2.5f, 5f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(11.47f, -1.62f)
                arcTo(1f, 1f, 0f, false, true, 21f, 6f)
                verticalLineToRelative(13.75f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, -0.78f, -1.63f)
                lineToRelative(12f, -15f)
                close()
                moveToRelative(-5.25f, 12.21f)
                curveToRelative(-0.13f, 0.17f, -0.01f, 0.41f, 0.2f, 0.41f)
                horizontalLineToRelative(2.33f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-2.98f)
                curveToRelative(0f, -0.23f, -0.3f, -0.34f, -0.45f, -0.15f)
                lineToRelative(-2.58f, 3.22f)
                close()
            }
        }.build()
        return _BinderTriangle24!!
    }

@Suppress("ObjectPropertyName")
private var _BinderTriangle24: ImageVector? = null
