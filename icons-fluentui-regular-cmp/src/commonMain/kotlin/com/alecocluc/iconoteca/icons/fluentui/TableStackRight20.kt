package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableStackRight20: ImageVector
    get() {
        if (_TableStackRight20 != null) {
            return _TableStackRight20!!
        }
        _TableStackRight20 = ImageVector.Builder(
            name = "TableStackRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.5f, 3f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-13f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(-5f, 0f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6.5f)
                close()
                moveTo(7f, 4f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                verticalLineTo(4f)
                close()
                moveToRelative(-3f, 8f)
                horizontalLineToRelative(3f)
                verticalLineTo(8f)
                horizontalLineTo(4f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(0f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-3f)
                horizontalLineTo(4f)
                close()
                moveToRelative(4f, 0f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-3f)
                horizontalLineTo(8f)
                close()
                moveToRelative(3f, -1f)
                verticalLineTo(8f)
                horizontalLineTo(8f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(0f, -8f)
                horizontalLineTo(8f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                verticalLineTo(4f)
                close()
            }
        }.build()
        return _TableStackRight20!!
    }

@Suppress("ObjectPropertyName")
private var _TableStackRight20: ImageVector? = null
