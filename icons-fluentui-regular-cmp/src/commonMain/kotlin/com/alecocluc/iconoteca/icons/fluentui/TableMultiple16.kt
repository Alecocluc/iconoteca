package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableMultiple16: ImageVector
    get() {
        if (_TableMultiple16 != null) {
            return _TableMultiple16!!
        }
        _TableMultiple16 = ImageVector.Builder(
            name = "TableMultiple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 4f)
                curveToRelative(0.6f, 0.46f, 1f, 1.18f, 1f, 2f)
                verticalLineToRelative(3.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 9.5f, 14f)
                horizontalLineTo(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, -1f)
                horizontalLineToRelative(4.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 13f, 9.5f)
                verticalLineTo(4f)
                close()
                moveTo(9.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 12f, 4.5f)
                verticalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9.5f, 12f)
                horizontalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 9.5f)
                verticalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(5f)
                close()
                moveTo(3f, 9f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(5f)
                verticalLineTo(9f)
                horizontalLineTo(3f)
                close()
                moveToRelative(3f, 0f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineTo(9f)
                horizontalLineTo(6f)
                close()
                moveToRelative(3f, 0f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(9f)
                horizontalLineTo(9f)
                close()
                moveTo(3f, 6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineTo(6f)
                horizontalLineTo(3f)
                close()
                moveToRelative(3f, 0f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineTo(6f)
                horizontalLineTo(6f)
                close()
                moveToRelative(3f, 0f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineTo(6f)
                horizontalLineTo(9f)
                close()
                moveTo(4.5f, 3f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(2f)
                verticalLineTo(3f)
                horizontalLineToRelative(-0.5f)
                close()
                moveTo(6f, 5f)
                horizontalLineToRelative(2f)
                verticalLineTo(3f)
                horizontalLineTo(6f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(3f, 0f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(9f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _TableMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _TableMultiple16: ImageVector? = null
