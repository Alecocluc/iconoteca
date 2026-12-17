package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TabInPrivate24: ImageVector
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
                moveTo(5f, 5.75f)
                verticalLineToRelative(0.54f)
                lineTo(6.3f, 5f)
                horizontalLineToRelative(-0.55f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                close()
                moveToRelative(0f, 1.96f)
                verticalLineToRelative(2.58f)
                lineTo(10.3f, 5f)
                horizontalLineTo(7.7f)
                lineTo(5f, 7.7f)
                close()
                moveTo(11.7f, 5f)
                lineTo(5f, 11.7f)
                verticalLineToRelative(2.6f)
                lineTo(14.3f, 5f)
                horizontalLineToRelative(-2.6f)
                close()
                moveToRelative(4f, 0f)
                lineTo(5f, 15.7f)
                verticalLineToRelative(2.59f)
                lineTo(18.3f, 5f)
                horizontalLineTo(15.7f)
                close()
                moveToRelative(3.3f, 0.7f)
                lineTo(5.7f, 19f)
                horizontalLineTo(8.3f)
                lineTo(19f, 8.3f)
                verticalLineTo(5.7f)
                close()
                moveToRelative(0f, 4f)
                lineTo(9.7f, 19f)
                horizontalLineToRelative(2.6f)
                lineToRelative(6.7f, -6.7f)
                verticalLineTo(9.7f)
                close()
                moveToRelative(0f, 4f)
                lineTo(13.7f, 19f)
                horizontalLineToRelative(2.6f)
                lineToRelative(2.7f, -2.7f)
                verticalLineToRelative(-2.6f)
                close()
                moveToRelative(0f, 4f)
                lineTo(17.7f, 19f)
                horizontalLineToRelative(0.55f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-0.54f)
                close()
            }
        }.build()
        return _TabInPrivate24!!
    }

@Suppress("ObjectPropertyName")
private var _TabInPrivate24: ImageVector? = null
