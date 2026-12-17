package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableResizeRow16: ImageVector
    get() {
        if (_TableResizeRow16 != null) {
            return _TableResizeRow16!!
        }
        _TableResizeRow16 = ImageVector.Builder(
            name = "TableResizeRow16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.85f, 6.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-0.65f, -0.64f)
                verticalLineToRelative(4.58f)
                lineToRelative(0.65f, -0.64f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(0.65f, 0.64f)
                verticalLineTo(5.71f)
                lineToRelative(-0.65f, 0.64f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineToRelative(1.5f, -1.5f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                close()
                moveTo(14f, 11.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineToRelative(7f)
                close()
                moveToRelative(-1.09f, 0.5f)
                horizontalLineTo(9.62f)
                lineToRelative(0.94f, -0.94f)
                lineToRelative(0.06f, -0.06f)
                horizontalLineTo(13f)
                verticalLineTo(5f)
                horizontalLineToRelative(-2.38f)
                arcToRelative(1.55f, 1.55f, 0f, false, false, -0.06f, -0.06f)
                lineTo(9.62f, 4f)
                horizontalLineToRelative(3.3f)
                curveToRelative(-0.21f, -0.58f, -0.77f, -1f, -1.42f, -1f)
                horizontalLineToRelative(-7f)
                curveToRelative(-0.65f, 0f, -1.2f, 0.42f, -1.41f, 1f)
                horizontalLineToRelative(3.29f)
                lineToRelative(-0.94f, 0.94f)
                lineToRelative(-0.06f, 0.06f)
                horizontalLineTo(3f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(2.38f)
                lineToRelative(0.06f, 0.06f)
                lineToRelative(0.94f, 0.94f)
                horizontalLineToRelative(-3.3f)
                curveToRelative(0.21f, 0.58f, 0.77f, 1f, 1.42f, 1f)
                horizontalLineToRelative(7f)
                curveToRelative(0.65f, 0f, 1.2f, -0.42f, 1.41f, -1f)
                close()
                moveToRelative(-7.47f, -0.94f)
                lineTo(5.5f, 11f)
                close()
            }
        }.build()
        return _TableResizeRow16!!
    }

@Suppress("ObjectPropertyName")
private var _TableResizeRow16: ImageVector? = null
