package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableResizeColumn20: ImageVector
    get() {
        if (_TableResizeColumn20 != null) {
            return _TableResizeColumn20!!
        }
        _TableResizeColumn20 = ImageVector.Builder(
            name = "TableResizeColumn20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 3f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                verticalLineToRelative(-4.38f)
                lineToRelative(0.06f, -0.06f)
                lineToRelative(1.5f, -1.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.12f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(1.6f, 1.6f, 0f, false, false, -0.06f, -0.06f)
                verticalLineTo(3f)
                close()
                moveToRelative(-1f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.5f, 1.5f)
                horizontalLineToRelative(-3f)
                arcTo(1.5f, 1.5f, 0f, false, false, 7f, 7f)
                verticalLineTo(3f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(-4.94f, 9.56f)
                curveToRelative(-0.3f, 0.3f, -0.68f, 0.44f, -1.06f, 0.44f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-4f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                horizontalLineToRelative(-3f)
                curveToRelative(0f, 0.38f, -0.15f, 0.77f, -0.44f, 1.06f)
                close()
                moveTo(6f, 17f)
                verticalLineToRelative(-4.38f)
                arcToRelative(1.55f, 1.55f, 0f, false, true, -0.06f, -0.06f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -2.12f)
                lineToRelative(1.5f, -1.5f)
                lineToRelative(0.06f, -0.06f)
                verticalLineTo(3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                close()
                moveToRelative(1.35f, -8.85f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-0.64f, 0.65f)
                horizontalLineToRelative(6.58f)
                lineToRelative(-0.64f, -0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(0.64f, -0.65f)
                horizontalLineTo(6.71f)
                lineToRelative(0.64f, 0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(1.5f, -1.5f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
            }
        }.build()
        return _TableResizeColumn20!!
    }

@Suppress("ObjectPropertyName")
private var _TableResizeColumn20: ImageVector? = null
