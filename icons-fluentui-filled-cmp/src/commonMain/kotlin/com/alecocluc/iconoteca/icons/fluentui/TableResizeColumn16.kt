package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableResizeColumn16: ImageVector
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
                moveTo(12f, 2.05f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2f, 2.45f)
                verticalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, 2.45f)
                verticalLineTo(9.62f)
                lineToRelative(0.56f, -0.56f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.12f)
                lineTo(12f, 6.38f)
                verticalLineTo(2.05f)
                close()
                moveTo(11f, 2f)
                verticalLineToRelative(3.38f)
                arcTo(1.5f, 1.5f, 0f, false, false, 8.5f, 6.5f)
                horizontalLineToRelative(-1f)
                arcTo(1.5f, 1.5f, 0f, false, false, 5f, 5.38f)
                verticalLineTo(2f)
                horizontalLineToRelative(6f)
                close()
                moveTo(4f, 13.95f)
                verticalLineTo(9.62f)
                lineToRelative(-0.56f, -0.56f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -2.12f)
                lineTo(4f, 6.38f)
                verticalLineTo(2.05f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2f, 2.45f)
                close()
                moveToRelative(3.06f, -3.39f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.06f, 0.06f)
                verticalLineTo(14f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-3.38f)
                arcTo(1.5f, 1.5f, 0f, false, true, 8.5f, 9.5f)
                horizontalLineToRelative(-1f)
                curveToRelative(0f, 0.38f, -0.15f, 0.77f, -0.44f, 1.06f)
                close()
                moveToRelative(-0.7f, -4.41f)
                curveToRelative(0.19f, 0.2f, 0.19f, 0.5f, 0f, 0.7f)
                lineToRelative(-0.65f, 0.65f)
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
            }
        }.build()
        return _TableResizeColumn16!!
    }

@Suppress("ObjectPropertyName")
private var _TableResizeColumn16: ImageVector? = null
