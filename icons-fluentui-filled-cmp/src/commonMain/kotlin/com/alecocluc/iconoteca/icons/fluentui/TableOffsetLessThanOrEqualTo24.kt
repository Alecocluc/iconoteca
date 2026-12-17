package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableOffsetLessThanOrEqualTo24: ImageVector
    get() {
        if (_TableOffsetLessThanOrEqualTo24 != null) {
            return _TableOffsetLessThanOrEqualTo24!!
        }
        _TableOffsetLessThanOrEqualTo24 = ImageVector.Builder(
            name = "TableOffsetLessThanOrEqualTo24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 3f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(11f)
                verticalLineTo(3f)
                close()
                moveToRelative(1.5f, 5.5f)
                horizontalLineTo(21f)
                verticalLineTo(6.25f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(15.5f)
                verticalLineToRelative(5.5f)
                close()
                moveTo(10f, 10f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(2.02f)
                arcTo(6.5f, 6.5f, 0f, false, true, 21f, 12.02f)
                verticalLineTo(10f)
                horizontalLineTo(10f)
                close()
                moveToRelative(-7f, 5.5f)
                horizontalLineToRelative(8.31f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 0.71f, 5.5f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(15.5f)
                close()
                moveTo(8.5f, 10f)
                horizontalLineTo(3f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(5.5f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(9f, 13f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, -11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, 11f)
                close()
                moveToRelative(-2f, -3f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveToRelative(3.39f, -5.81f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.08f, 0.7f)
                lineTo(16.8f, 16.5f)
                lineToRelative(2.01f, 1.61f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.62f, 0.78f)
                lineToRelative(-2.5f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.78f)
                lineToRelative(2.5f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.08f)
                close()
            }
        }.build()
        return _TableOffsetLessThanOrEqualTo24!!
    }

@Suppress("ObjectPropertyName")
private var _TableOffsetLessThanOrEqualTo24: ImageVector? = null
