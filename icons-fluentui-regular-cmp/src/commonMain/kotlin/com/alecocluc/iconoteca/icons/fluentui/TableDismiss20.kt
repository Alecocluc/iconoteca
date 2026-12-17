package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableDismiss20: ImageVector
    get() {
        if (_TableDismiss20 != null) {
            return _TableDismiss20!!
        }
        _TableDismiss20 = ImageVector.Builder(
            name = "TableDismiss20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 5.5f)
                verticalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineToRelative(4.1f)
                curveToRelative(-0.16f, -0.32f, -0.3f, -0.65f, -0.4f, -1f)
                horizontalLineTo(8f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(1.2f)
                curveToRelative(0.1f, -0.35f, 0.24f, -0.68f, 0.4f, -1f)
                horizontalLineTo(8f)
                verticalLineTo(8f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(1.6f)
                curveToRelative(0.32f, -0.16f, 0.65f, -0.3f, 1f, -0.4f)
                verticalLineTo(8f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(1.2f)
                curveToRelative(0.35f, 0.1f, 0.68f, 0.24f, 1f, 0.4f)
                verticalLineTo(5.5f)
                close()
                moveToRelative(-13f, 9f)
                verticalLineTo(13f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                horizontalLineTo(5.36f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 14.5f)
                close()
                moveTo(12f, 4f)
                verticalLineToRelative(3f)
                horizontalLineTo(8f)
                verticalLineTo(4f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(1f, 0f)
                horizontalLineTo(14.64f)
                arcTo(1.5f, 1.5f, 0f, false, true, 16f, 5.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(-3f)
                verticalLineTo(4f)
                close()
                moveTo(7f, 4f)
                verticalLineToRelative(3f)
                horizontalLineTo(4f)
                verticalLineTo(5.36f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5.5f, 4f)
                horizontalLineTo(7f)
                close()
                moveToRelative(0f, 4f)
                verticalLineToRelative(4f)
                horizontalLineTo(4f)
                verticalLineTo(8f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(12f, 6.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-3.8f, 0f)
                lineToRelative(1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-1.15f, 1.14f)
                lineToRelative(-1.15f, -1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.14f, 1.15f)
                lineToRelative(-1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.15f, -1.14f)
                lineToRelative(1.15f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-1.14f, -1.15f)
                close()
            }
        }.build()
        return _TableDismiss20!!
    }

@Suppress("ObjectPropertyName")
private var _TableDismiss20: ImageVector? = null
