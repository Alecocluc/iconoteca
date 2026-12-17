package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableArrowUp20: ImageVector
    get() {
        if (_TableArrowUp20 != null) {
            return _TableArrowUp20!!
        }
        _TableArrowUp20 = ImageVector.Builder(
            name = "TableArrowUp20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 7f)
                horizontalLineToRelative(-4f)
                verticalLineTo(3f)
                horizontalLineToRelative(1.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                verticalLineTo(7f)
                close()
                moveTo(7f, 8f)
                verticalLineToRelative(4f)
                horizontalLineTo(3f)
                verticalLineTo(8f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(5f, 1.6f)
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
                moveTo(9.2f, 13f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0.4f, 4f)
                horizontalLineTo(8f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(1.2f)
                close()
                moveTo(3f, 13f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineTo(13f)
                close()
                moveToRelative(9f, -10f)
                verticalLineToRelative(4f)
                horizontalLineTo(8f)
                verticalLineTo(3f)
                horizontalLineToRelative(4f)
                close()
                moveTo(7f, 7f)
                verticalLineTo(3f)
                horizontalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 5.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(12f, 7.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.15f, 0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.35f, -0.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.35f, 0.15f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineTo(14f, 13.71f)
                verticalLineToRelative(2.79f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineToRelative(-2.8f)
                lineToRelative(1.15f, 1.15f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                close()
            }
        }.build()
        return _TableArrowUp20!!
    }

@Suppress("ObjectPropertyName")
private var _TableArrowUp20: ImageVector? = null
