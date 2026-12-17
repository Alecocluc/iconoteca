package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BinderTriangle32: ImageVector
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
                moveTo(3f, 5.25f)
                curveTo(3f, 3.45f, 4.45f, 2f, 6.25f, 2f)
                horizontalLineToRelative(13.5f)
                curveTo(21.55f, 2f, 23f, 3.46f, 23f, 5.25f)
                verticalLineToRelative(3.66f)
                lineToRelative(-2f, 2.33f)
                verticalLineTo(5.25f)
                curveTo(21f, 4.56f, 20.44f, 4f, 19.75f, 4f)
                horizontalLineTo(6.25f)
                curveTo(5.55f, 4f, 5f, 4.56f, 5f, 5.25f)
                verticalLineTo(6f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(5f)
                verticalLineToRelative(0.75f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(3.82f)
                lineToRelative(-1.72f, 2f)
                horizontalLineToRelative(-2.1f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 22.75f)
                verticalLineTo(22f)
                horizontalLineTo(2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-5f)
                horizontalLineTo(2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(1f)
                verticalLineTo(8f)
                horizontalLineTo(2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-0.75f)
                close()
                moveTo(10f, 9f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(15f, 7.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.32f, -0.49f)
                lineToRelative(-7.67f, 8.95f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.57f, 1.24f)
                horizontalLineTo(24f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-8.7f)
                close()
                moveTo(23f, 24f)
                horizontalLineToRelative(-3.7f)
                lineToRelative(3.7f, -4.32f)
                verticalLineTo(24f)
                close()
                moveToRelative(6f, -16.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.64f, -0.97f)
                lineToRelative(-18f, 21f)
                arcTo(1.5f, 1.5f, 0f, false, false, 9.5f, 30f)
                horizontalLineToRelative(16.25f)
                curveToRelative(1.8f, 0f, 3.25f, -1.45f, 3.25f, -3.25f)
                verticalLineTo(7.5f)
                close()
                moveToRelative(-2f, 1.35f)
                verticalLineToRelative(17.9f)
                curveToRelative(0f, 0.7f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineTo(10.59f)
                lineToRelative(16.4f, -19.15f)
                close()
            }
        }.build()
        return _BinderTriangle32!!
    }

@Suppress("ObjectPropertyName")
private var _BinderTriangle32: ImageVector? = null
