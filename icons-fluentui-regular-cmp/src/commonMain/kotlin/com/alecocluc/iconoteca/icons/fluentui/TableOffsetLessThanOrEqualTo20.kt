package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableOffsetLessThanOrEqualTo20: ImageVector
    get() {
        if (_TableOffsetLessThanOrEqualTo20 != null) {
            return _TableOffsetLessThanOrEqualTo20!!
        }
        _TableOffsetLessThanOrEqualTo20 = ImageVector.Builder(
            name = "TableOffsetLessThanOrEqualTo20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 5.5f)
                verticalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineToRelative(4.1f)
                curveToRelative(-0.16f, -0.32f, -0.3f, -0.65f, -0.4f, -1f)
                horizontalLineTo(5.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 14.5f)
                verticalLineTo(13f)
                horizontalLineToRelative(5.2f)
                curveToRelative(0.1f, -0.35f, 0.24f, -0.68f, 0.4f, -1f)
                horizontalLineTo(8f)
                verticalLineTo(8f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(1.2f)
                curveToRelative(0.35f, 0.1f, 0.68f, 0.24f, 1f, 0.4f)
                verticalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(7f, 12f)
                horizontalLineTo(4f)
                verticalLineTo(8f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(4f)
                close()
                moveTo(4f, 7f)
                verticalLineTo(5.5f)
                curveTo(4f, 4.67f, 4.67f, 4f, 5.5f, 4f)
                horizontalLineTo(12f)
                verticalLineToRelative(3f)
                horizontalLineTo(4f)
                close()
                moveToRelative(12f, -1.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(-3f)
                verticalLineTo(4f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
                moveTo(14.5f, 19f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveTo(13f, 16f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(2.4f, -4.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.1f, 0.7f)
                lineTo(13.83f, 13f)
                lineToRelative(1.47f, 1.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.6f, 0.8f)
                lineToRelative(-2f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.8f)
                lineToRelative(2f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.1f)
                close()
            }
        }.build()
        return _TableOffsetLessThanOrEqualTo20!!
    }

@Suppress("ObjectPropertyName")
private var _TableOffsetLessThanOrEqualTo20: ImageVector? = null
