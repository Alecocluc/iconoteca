package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TabInPrivate24: ImageVector
    get() {
        if (_TabInPrivate24 != null) {
            return _TabInPrivate24!!
        }
        _TabInPrivate24 = ImageVector.Builder(
            name = "TabInPrivate24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.75f, 3f)
                horizontalLineToRelative(12.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 21f, 5.75f)
                verticalLineToRelative(12.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 18.25f, 21f)
                horizontalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 3f, 18.25f)
                verticalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5.75f, 3f)
                close()
                moveTo(4.5f, 5.75f)
                verticalLineToRelative(1.04f)
                lineTo(6.8f, 4.5f)
                horizontalLineTo(5.74f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                close()
                moveToRelative(0f, 2.46f)
                verticalLineToRelative(2.58f)
                lineToRelative(6.3f, -6.29f)
                horizontalLineTo(8.2f)
                lineTo(4.5f, 8.2f)
                close()
                moveToRelative(7.7f, -3.71f)
                lineToRelative(-7.7f, 7.7f)
                verticalLineToRelative(2.6f)
                lineTo(14.8f, 4.5f)
                horizontalLineToRelative(-2.6f)
                close()
                moveToRelative(4f, 0f)
                lineTo(4.5f, 16.2f)
                verticalLineToRelative(2.05f)
                curveToRelative(0f, 0.16f, 0.03f, 0.32f, 0.09f, 0.46f)
                lineTo(18.7f, 4.59f)
                curveToRelative(-0.14f, -0.06f, -0.3f, -0.09f, -0.46f, -0.09f)
                horizontalLineToRelative(-2.04f)
                close()
                moveToRelative(3.21f, 0.8f)
                lineTo(5.3f, 19.4f)
                curveToRelative(0.14f, 0.06f, 0.3f, 0.09f, 0.46f, 0.09f)
                horizontalLineToRelative(2.04f)
                lineTo(19.5f, 7.8f)
                verticalLineTo(5.74f)
                curveToRelative(0f, -0.16f, -0.03f, -0.32f, -0.09f, -0.46f)
                close()
                moveToRelative(0.09f, 3.9f)
                lineTo(9.2f, 19.5f)
                horizontalLineToRelative(2.6f)
                lineToRelative(7.7f, -7.7f)
                verticalLineTo(9.2f)
                close()
                moveToRelative(0f, 4f)
                lineToRelative(-6.3f, 6.3f)
                horizontalLineToRelative(2.6f)
                lineToRelative(3.7f, -3.7f)
                verticalLineToRelative(-2.6f)
                close()
                moveToRelative(0f, 4f)
                lineToRelative(-2.3f, 2.3f)
                horizontalLineToRelative(1.05f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-1.04f)
                close()
            }
        }.build()
        return _TabInPrivate24!!
    }

@Suppress("ObjectPropertyName")
private var _TabInPrivate24: ImageVector? = null
