package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ContentSettings32: ImageVector
    get() {
        if (_ContentSettings32 != null) {
            return _ContentSettings32!!
        }
        _ContentSettings32 = ImageVector.Builder(
            name = "ContentSettings32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 4f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, 5f)
                verticalLineToRelative(14f)
                arcToRelative(5f, 5f, 0f, false, false, 5f, 5f)
                horizontalLineToRelative(5f)
                arcToRelative(9.99f, 9.99f, 0f, false, true, -1.17f, -2f)
                horizontalLineTo(9f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(10f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(2.83f)
                curveToRelative(0.72f, 0.32f, 1.39f, 0.71f, 2f, 1.17f)
                verticalLineTo(9f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, -5f)
                horizontalLineTo(9f)
                close()
                moveToRelative(16.83f, 4f)
                horizontalLineTo(6.17f)
                arcTo(3f, 3f, 0f, false, true, 9f, 6f)
                horizontalLineToRelative(14f)
                arcToRelative(3f, 3f, 0f, false, true, 2.83f, 2f)
                close()
                moveTo(16f, 14f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(3.2f)
                curveToRelative(-0.13f, -0.65f, -0.2f, -1.32f, -0.2f, -2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(2f)
                curveToRelative(0.57f, -0.76f, 1.25f, -1.43f, 2f, -2f)
                close()
                moveToRelative(0.68f, 14.57f)
                lineToRelative(0.04f, -0.16f)
                arcToRelative(4f, 4f, 0f, false, false, -2.9f, -5.02f)
                curveToRelative(-0.12f, -0.9f, -0.1f, -1.82f, 0.08f, -2.74f)
                arcToRelative(4f, 4f, 0f, false, false, 2.88f, -4.99f)
                curveToRelative(0.7f, -0.6f, 1.5f, -1.1f, 2.34f, -1.43f)
                arcToRelative(4f, 4f, 0f, false, false, 5.8f, 0f)
                lineToRelative(0.1f, -0.12f)
                arcToRelative(7.96f, 7.96f, 0f, false, true, 2.3f, 1.32f)
                lineToRelative(-0.04f, 0.16f)
                arcToRelative(4f, 4f, 0f, false, false, 2.9f, 5.02f)
                curveToRelative(0.12f, 0.9f, 0.1f, 1.82f, -0.08f, 2.74f)
                arcToRelative(4f, 4f, 0f, false, false, -2.88f, 4.99f)
                curveToRelative(-0.7f, 0.61f, -1.5f, 1.1f, -2.34f, 1.43f)
                arcToRelative(4f, 4f, 0f, false, false, -5.8f, 0f)
                lineToRelative(-0.1f, 0.12f)
                arcToRelative(7.97f, 7.97f, 0f, false, true, -2.3f, -1.32f)
                close()
                moveTo(20.85f, 24f)
                curveToRelative(1.06f, 0.61f, 2.44f, 0.22f, 3.08f, -0.88f)
                curveToRelative(0.64f, -1.1f, 0.29f, -2.5f, -0.78f, -3.12f)
                arcToRelative(2.27f, 2.27f, 0f, false, false, -3.08f, 0.89f)
                curveToRelative(-0.64f, 1.1f, -0.3f, 2.5f, 0.78f, 3.1f)
                close()
            }
        }.build()
        return _ContentSettings32!!
    }

@Suppress("ObjectPropertyName")
private var _ContentSettings32: ImageVector? = null
