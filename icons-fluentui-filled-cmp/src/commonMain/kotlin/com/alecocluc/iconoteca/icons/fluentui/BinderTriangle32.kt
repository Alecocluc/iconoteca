package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BinderTriangle32: ImageVector
    get() {
        if (_BinderTriangle32 != null) {
            return _BinderTriangle32!!
        }
        _BinderTriangle32 = ImageVector.Builder(
            name = "BinderTriangle32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.25f, 2f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 5.25f)
                verticalLineTo(6f)
                horizontalLineTo(2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(5f)
                horizontalLineTo(2f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(5f)
                horizontalLineTo(2f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(0.75f)
                curveTo(3f, 24.55f, 4.46f, 26f, 6.25f, 26f)
                horizontalLineTo(7.7f)
                lineTo(23f, 8.14f)
                verticalLineTo(5.25f)
                curveTo(23f, 3.45f, 21.54f, 2f, 19.75f, 2f)
                horizontalLineTo(6.25f)
                close()
                moveTo(10f, 9f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                close()
                moveToRelative(19f, -1.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.64f, -0.97f)
                lineToRelative(-18f, 21f)
                arcTo(1.5f, 1.5f, 0f, false, false, 9.5f, 30f)
                horizontalLineToRelative(16.25f)
                curveToRelative(1.8f, 0f, 3.25f, -1.45f, 3.25f, -3.25f)
                verticalLineTo(7.5f)
                close()
                moveToRelative(-5.88f, 10.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.88f, 0.33f)
                verticalLineTo(24f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-4.82f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.38f, -0.83f)
                lineToRelative(5.32f, -6.2f)
                close()
            }
        }.build()
        return _BinderTriangle32!!
    }

@Suppress("ObjectPropertyName")
private var _BinderTriangle32: ImageVector? = null
