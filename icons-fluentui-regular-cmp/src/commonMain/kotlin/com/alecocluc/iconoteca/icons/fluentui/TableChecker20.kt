package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableChecker20: ImageVector
    get() {
        if (_TableChecker20 != null) {
            return _TableChecker20!!
        }
        _TableChecker20 = ImageVector.Builder(
            name = "TableChecker20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 5.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(1f)
                verticalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineTo(9f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
                moveTo(3f, 9f)
                verticalLineToRelative(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineTo(11f)
                verticalLineToRelative(-1f)
                horizontalLineTo(5.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 14.5f)
                verticalLineTo(9f)
                horizontalLineTo(3f)
                close()
                moveToRelative(2.5f, -6f)
                horizontalLineTo(8f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(2.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(12f)
                verticalLineToRelative(-4f)
                horizontalLineTo(7f)
                verticalLineTo(8f)
                horizontalLineTo(3f)
                verticalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                close()
                moveToRelative(9f, 13f)
                curveToRelative(0.78f, 0f, 1.42f, -0.6f, 1.5f, -1.36f)
                verticalLineTo(13f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(1.5f)
                close()
                moveTo(12f, 8f)
                horizontalLineTo(8f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                verticalLineTo(8f)
                close()
                moveTo(4f, 7f)
                horizontalLineToRelative(3f)
                verticalLineTo(4f)
                horizontalLineTo(5.5f)
                curveToRelative(-0.78f, 0f, -1.42f, 0.6f, -1.5f, 1.36f)
                verticalLineTo(7f)
                close()
            }
        }.build()
        return _TableChecker20!!
    }

@Suppress("ObjectPropertyName")
private var _TableChecker20: ImageVector? = null
