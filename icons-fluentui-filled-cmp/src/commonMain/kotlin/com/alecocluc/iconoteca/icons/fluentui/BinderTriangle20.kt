package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BinderTriangle20: ImageVector
    get() {
        if (_BinderTriangle20 != null) {
            return _BinderTriangle20!!
        }
        _BinderTriangle20 = ImageVector.Builder(
            name = "BinderTriangle20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(3f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(1.35f)
                lineTo(14f, 5.9f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(5f)
                close()
                moveToRelative(1.5f, 4f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(10.17f, -1.73f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.33f, 0.48f)
                verticalLineTo(16f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.57f, -1.23f)
                lineToRelative(10.5f, -12.5f)
                close()
                moveTo(15f, 14.25f)
                verticalLineToRelative(-2.64f)
                curveToRelative(0f, -0.23f, -0.29f, -0.34f, -0.44f, -0.16f)
                lineToRelative(-2.64f, 3.14f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, 0.2f, 0.41f)
                horizontalLineToRelative(2.13f)
                curveToRelative(0.41f, 0f, 0.75f, -0.33f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _BinderTriangle20!!
    }

@Suppress("ObjectPropertyName")
private var _BinderTriangle20: ImageVector? = null
