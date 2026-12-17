package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableResizeRow20: ImageVector
    get() {
        if (_TableResizeRow20 != null) {
            return _TableResizeRow20!!
        }
        _TableResizeRow20 = ImageVector.Builder(
            name = "TableResizeRow20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 14f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                horizontalLineToRelative(4.38f)
                lineToRelative(0.06f, 0.06f)
                lineToRelative(1.5f, 1.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.12f, 0f)
                lineToRelative(1.5f, -1.5f)
                lineToRelative(0.06f, -0.06f)
                horizontalLineTo(17f)
                close()
                moveToRelative(0f, -1f)
                horizontalLineToRelative(-4f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.5f, -1.5f)
                verticalLineToRelative(-3f)
                arcTo(1.5f, 1.5f, 0f, false, false, 13f, 7f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(6f)
                close()
                moveTo(7.44f, 8.06f)
                arcTo(1.5f, 1.5f, 0f, false, true, 7f, 7f)
                horizontalLineTo(3f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(4f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.5f, -1.5f)
                verticalLineToRelative(-3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.06f, -0.44f)
                close()
                moveTo(3f, 6f)
                horizontalLineToRelative(4.38f)
                lineToRelative(0.06f, -0.06f)
                lineToRelative(1.5f, -1.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, 0f)
                lineToRelative(1.5f, 1.5f)
                lineToRelative(0.06f, 0.06f)
                horizontalLineTo(17f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                close()
                moveToRelative(8.85f, 1.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-0.65f, -0.64f)
                verticalLineToRelative(6.58f)
                lineToRelative(0.65f, -0.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(0.65f, 0.64f)
                verticalLineTo(6.71f)
                lineToRelative(-0.65f, 0.64f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineToRelative(1.5f, -1.5f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                close()
            }
        }.build()
        return _TableResizeRow20!!
    }

@Suppress("ObjectPropertyName")
private var _TableResizeRow20: ImageVector? = null
