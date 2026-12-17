package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ContentSettings32: ImageVector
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
                moveTo(4f, 9f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, -5f)
                horizontalLineToRelative(14f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, 5f)
                verticalLineToRelative(5f)
                arcToRelative(9.99f, 9.99f, 0f, false, false, -2.5f, -1.37f)
                verticalLineTo(10f)
                horizontalLineToRelative(-19f)
                verticalLineToRelative(13f)
                arcTo(2.5f, 2.5f, 0f, false, false, 9f, 25.5f)
                horizontalLineToRelative(3.63f)
                arcTo(10f, 10f, 0f, false, false, 14f, 28f)
                horizontalLineTo(9f)
                arcToRelative(5f, 5f, 0f, false, true, -5f, -5f)
                verticalLineTo(9f)
                close()
                moveToRelative(12f, 4f)
                verticalLineToRelative(1f)
                curveToRelative(-0.75f, 0.57f, -1.43f, 1.24f, -2f, 2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(2f)
                curveToRelative(0f, 0.68f, 0.07f, 1.35f, 0.2f, 2f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(13f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                close()
                moveToRelative(0.68f, 15.57f)
                lineToRelative(0.04f, -0.16f)
                arcToRelative(4f, 4f, 0f, false, false, -2.9f, -5.02f)
                curveToRelative(-0.12f, -0.9f, -0.1f, -1.82f, 0.08f, -2.74f)
                arcToRelative(4f, 4f, 0f, false, false, 2.88f, -4.99f)
                curveToRelative(0.7f, -0.6f, 1.5f, -1.1f, 2.34f, -1.43f)
                arcToRelative(4f, 4f, 0f, false, false, 5.8f, 0f)
                lineToRelative(0.1f, -0.12f)
                arcToRelative(7.97f, 7.97f, 0f, false, true, 2.3f, 1.32f)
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
                curveToRelative(0.64f, -1.1f, 0.3f, -2.5f, -0.78f, -3.12f)
                arcToRelative(2.27f, 2.27f, 0f, false, false, -3.08f, 0.89f)
                curveToRelative(-0.64f, 1.1f, -0.3f, 2.5f, 0.78f, 3.1f)
                close()
            }
        }.build()
        return _ContentSettings32!!
    }

@Suppress("ObjectPropertyName")
private var _ContentSettings32: ImageVector? = null
