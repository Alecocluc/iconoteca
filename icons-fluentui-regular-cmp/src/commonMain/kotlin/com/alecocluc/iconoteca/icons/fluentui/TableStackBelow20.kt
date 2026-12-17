package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableStackBelow20: ImageVector
    get() {
        if (_TableStackBelow20 != null) {
            return _TableStackBelow20!!
        }
        _TableStackBelow20 = ImageVector.Builder(
            name = "TableStackBelow20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 16.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(13f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                close()
                moveToRelative(0f, -5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(6.5f)
                close()
                moveTo(16f, 7f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                close()
                moveTo(8f, 4f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(4f)
                verticalLineTo(4f)
                horizontalLineTo(8f)
                close()
                moveTo(7f, 4f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                verticalLineTo(4f)
                close()
                moveToRelative(0f, 4f)
                horizontalLineTo(4f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                verticalLineTo(8f)
                close()
                moveToRelative(1f, 3f)
                horizontalLineToRelative(4f)
                verticalLineTo(8f)
                horizontalLineTo(8f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(8f, 0f)
                verticalLineTo(8f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                close()
            }
        }.build()
        return _TableStackBelow20!!
    }

@Suppress("ObjectPropertyName")
private var _TableStackBelow20: ImageVector? = null
