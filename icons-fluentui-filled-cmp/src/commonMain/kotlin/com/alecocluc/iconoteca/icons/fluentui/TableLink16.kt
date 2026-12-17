package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableLink16: ImageVector
    get() {
        if (_TableLink16 != null) {
            return _TableLink16!!
        }
        _TableLink16 = ImageVector.Builder(
            name = "TableLink16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(3f)
                verticalLineTo(2f)
                horizontalLineToRelative(-0.5f)
                close()
                moveTo(6f, 2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(4f)
                verticalLineTo(2f)
                horizontalLineTo(6f)
                close()
                moveTo(5f, 6f)
                horizontalLineTo(2f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(3f)
                verticalLineTo(6f)
                close()
                moveToRelative(1f, 4f)
                verticalLineTo(6f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3f)
                horizontalLineTo(8.5f)
                curveToRelative(-0.95f, 0f, -1.82f, 0.38f, -2.45f, 1f)
                horizontalLineTo(6f)
                close()
                moveToRelative(6.5f, -1f)
                curveToRelative(0.54f, 0f, 1.05f, 0.12f, 1.5f, 0.34f)
                verticalLineTo(6f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(1.5f)
                close()
                moveTo(5f, 11f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(9f, -6f)
                verticalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineTo(11f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(-5.5f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                horizontalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                horizontalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.5f)
                close()
                moveToRelative(3.5f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineTo(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                horizontalLineTo(12f)
                close()
                moveToRelative(-4f, 2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _TableLink16!!
    }

@Suppress("ObjectPropertyName")
private var _TableLink16: ImageVector? = null
