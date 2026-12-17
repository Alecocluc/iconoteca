package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableResizeColumn16: ImageVector
    get() {
        if (_TableResizeColumn16 != null) {
            return _TableResizeColumn16!!
        }
        _TableResizeColumn16 = ImageVector.Builder(
            name = "TableResizeColumn16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.35f, 6.15f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-0.64f, 0.65f)
                horizontalLineToRelative(4.58f)
                lineToRelative(-0.64f, -0.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(0.64f, -0.65f)
                horizontalLineTo(5.71f)
                lineToRelative(0.64f, 0.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(1.5f, -1.5f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
                moveTo(11.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                close()
                moveToRelative(0.5f, 1.09f)
                verticalLineToRelative(3.29f)
                lineToRelative(-0.94f, -0.94f)
                arcToRelative(1.6f, 1.6f, 0f, false, false, -0.06f, -0.06f)
                verticalLineTo(3f)
                horizontalLineTo(5f)
                verticalLineToRelative(2.38f)
                lineToRelative(-0.06f, 0.06f)
                lineToRelative(-0.94f, 0.94f)
                verticalLineToRelative(-3.3f)
                curveToRelative(-0.58f, 0.21f, -1f, 0.77f, -1f, 1.42f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.65f, 0.42f, 1.2f, 1f, 1.41f)
                verticalLineTo(9.62f)
                lineToRelative(0.94f, 0.94f)
                lineToRelative(0.06f, 0.06f)
                verticalLineTo(13f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-2.38f)
                lineToRelative(0.06f, -0.06f)
                lineToRelative(0.94f, -0.94f)
                verticalLineToRelative(3.3f)
                curveToRelative(0.58f, -0.21f, 1f, -0.77f, 1f, -1.42f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -0.65f, -0.42f, -1.2f, -1f, -1.41f)
                close()
                moveToRelative(-0.94f, 7.47f)
                lineTo(11f, 10.5f)
                close()
            }
        }.build()
        return _TableResizeColumn16!!
    }

@Suppress("ObjectPropertyName")
private var _TableResizeColumn16: ImageVector? = null
