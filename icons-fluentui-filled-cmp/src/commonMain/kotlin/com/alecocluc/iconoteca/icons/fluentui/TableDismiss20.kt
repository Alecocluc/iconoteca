package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableDismiss20: ImageVector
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
                moveTo(13f, 7f)
                horizontalLineToRelative(4f)
                verticalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineTo(13f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(-6f, 5f)
                verticalLineTo(8f)
                horizontalLineTo(3f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(2.6f, 0f)
                arcTo(5.52f, 5.52f, 0f, false, true, 12f, 9.6f)
                verticalLineTo(8f)
                horizontalLineTo(8f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(1.6f)
                close()
                moveToRelative(4.9f, -3f)
                curveToRelative(0.9f, 0f, 1.75f, 0.22f, 2.5f, 0.6f)
                verticalLineTo(8f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(1.2f)
                curveToRelative(0.48f, -0.13f, 0.98f, -0.2f, 1.5f, -0.2f)
                close()
                moveTo(9f, 14.5f)
                curveToRelative(0f, -0.52f, 0.07f, -1.02f, 0.2f, -1.5f)
                horizontalLineTo(8f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(1.6f)
                curveToRelative(-0.38f, -0.75f, -0.6f, -1.6f, -0.6f, -2.5f)
                close()
                moveTo(7f, 13f)
                horizontalLineTo(3f)
                verticalLineToRelative(1.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineTo(7f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(5f, -6f)
                verticalLineTo(3f)
                horizontalLineTo(8f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                close()
                moveTo(7f, 3f)
                verticalLineToRelative(4f)
                horizontalLineTo(3f)
                verticalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineTo(7f)
                close()
                moveToRelative(12f, 11.5f)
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
