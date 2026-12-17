package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableResizeRow16: ImageVector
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
                moveTo(13.95f, 12f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.45f, 2f)
                horizontalLineToRelative(-7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.45f, -2f)
                horizontalLineToRelative(4.33f)
                lineToRelative(0.56f, 0.56f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.12f, 0f)
                lineToRelative(0.56f, -0.56f)
                horizontalLineToRelative(4.33f)
                close()
                moveToRelative(0.05f, -1f)
                horizontalLineToRelative(-3.38f)
                arcTo(1.5f, 1.5f, 0f, false, false, 9.5f, 8.5f)
                verticalLineToRelative(-1f)
                arcTo(1.5f, 1.5f, 0f, false, false, 10.62f, 5f)
                horizontalLineTo(14f)
                verticalLineToRelative(6f)
                close()
                moveTo(2.05f, 4f)
                horizontalLineToRelative(4.33f)
                lineToRelative(0.56f, -0.56f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, 0f)
                lineToRelative(0.56f, 0.56f)
                horizontalLineToRelative(4.33f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.45f, -2f)
                horizontalLineToRelative(-7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.45f, 2f)
                close()
                moveToRelative(3.39f, 3.06f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5.38f, 5f)
                horizontalLineTo(2f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(3.38f)
                arcTo(1.5f, 1.5f, 0f, false, true, 6.5f, 8.5f)
                verticalLineToRelative(-1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.06f, -0.44f)
                close()
                moveToRelative(4.41f, -0.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineTo(8.5f, 5.7f)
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
            }
        }.build()
        return _TableResizeRow16!!
    }

@Suppress("ObjectPropertyName")
private var _TableResizeRow16: ImageVector? = null
