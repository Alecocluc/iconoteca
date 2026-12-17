package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableFreezeColumnDismiss20: ImageVector
    get() {
        if (_TableFreezeColumnDismiss20 != null) {
            return _TableFreezeColumnDismiss20!!
        }
        _TableFreezeColumnDismiss20 = ImageVector.Builder(
            name = "TableFreezeColumnDismiss20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 10f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveTo(12f, 7f)
                horizontalLineTo(8f)
                verticalLineTo(4f)
                horizontalLineTo(5.5f)
                curveTo(4.67f, 4f, 4f, 4.67f, 4f, 5.5f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(8f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(1.2f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0.4f, 4f)
                horizontalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineTo(12f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(4.35f, 5.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-1.15f, 1.14f)
                lineToRelative(-1.15f, -1.14f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1.14f, 1.15f)
                lineToRelative(-1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(1.15f, -1.14f)
                lineToRelative(1.15f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineToRelative(-1.14f, -1.15f)
                lineToRelative(1.14f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
                moveTo(12f, 9.6f)
                arcTo(5.52f, 5.52f, 0f, false, false, 9.6f, 12f)
                horizontalLineTo(8f)
                verticalLineTo(8f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(1.6f)
                close()
                moveToRelative(5f, 0f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, -4f, -0.4f)
                verticalLineTo(8f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(1.6f)
                close()
                moveTo(14.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(-4f)
                verticalLineTo(3f)
                horizontalLineToRelative(1.5f)
                close()
            }
        }.build()
        return _TableFreezeColumnDismiss20!!
    }

@Suppress("ObjectPropertyName")
private var _TableFreezeColumnDismiss20: ImageVector? = null
