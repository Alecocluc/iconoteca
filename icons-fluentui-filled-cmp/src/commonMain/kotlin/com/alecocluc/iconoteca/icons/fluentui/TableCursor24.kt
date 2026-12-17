package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableCursor24: ImageVector
    get() {
        if (_TableCursor24 != null) {
            return _TableCursor24!!
        }
        _TableCursor24 = ImageVector.Builder(
            name = "TableCursor24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 21f)
                horizontalLineTo(14f)
                verticalLineToRelative(-5f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(5f)
                close()
                moveTo(21f, 14.5f)
                horizontalLineToRelative(-1.31f)
                lineToRelative(-2.64f, -2.92f)
                curveToRelative(-0.28f, -0.31f, -0.65f, -0.5f, -1.05f, -0.56f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(-6.5f, -5f)
                verticalLineToRelative(2.03f)
                curveToRelative(-0.31f, 0.32f, -0.5f, 0.75f, -0.5f, 1.22f)
                verticalLineToRelative(1.75f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(5f)
                close()
                moveTo(21f, 8f)
                verticalLineTo(6.25f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(16f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(-6.5f, -5f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(5f)
                verticalLineTo(3f)
                close()
                moveTo(8f, 3f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineTo(8f)
                horizontalLineToRelative(5f)
                verticalLineTo(3f)
                close()
                moveTo(3f, 9.5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-5f)
                horizontalLineTo(3f)
                close()
                moveTo(3f, 16f)
                verticalLineToRelative(1.75f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineTo(8f)
                verticalLineToRelative(-5f)
                horizontalLineTo(3f)
                close()
                moveToRelative(12.49f, -3.95f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.82f, 0.2f)
                lineToRelative(6.37f, 7.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, 1.23f)
                lineToRelative(-3.54f, -0.88f)
                lineToRelative(-2.03f, 3.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.37f, -0.42f)
                verticalLineToRelative(-9.5f)
                curveToRelative(0f, -0.31f, 0.2f, -0.59f, 0.49f, -0.7f)
                close()
            }
        }.build()
        return _TableCursor24!!
    }

@Suppress("ObjectPropertyName")
private var _TableCursor24: ImageVector? = null
