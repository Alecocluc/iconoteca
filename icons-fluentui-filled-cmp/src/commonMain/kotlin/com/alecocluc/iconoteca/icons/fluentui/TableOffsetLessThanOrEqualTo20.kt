package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableOffsetLessThanOrEqualTo20: ImageVector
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
                horizontalLineTo(12f)
                verticalLineToRelative(4f)
                horizontalLineTo(3f)
                verticalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                close()
                moveTo(8f, 8f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(1.6f)
                arcTo(5.48f, 5.48f, 0f, false, false, 9.6f, 12f)
                horizontalLineTo(8f)
                verticalLineTo(8f)
                close()
                moveToRelative(1f, 6.5f)
                curveToRelative(0f, -0.52f, 0.07f, -1.02f, 0.2f, -1.5f)
                horizontalLineTo(3f)
                verticalLineToRelative(1.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineToRelative(4.1f)
                curveToRelative(-0.38f, -0.75f, -0.6f, -1.6f, -0.6f, -2.5f)
                close()
                moveTo(7f, 12f)
                verticalLineTo(8f)
                horizontalLineTo(3f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(6f, -5f)
                horizontalLineToRelative(4f)
                verticalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineTo(13f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(1.5f, 12f)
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
