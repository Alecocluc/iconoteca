package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableSimpleMultiple20: ImageVector
    get() {
        if (_TableSimpleMultiple20 != null) {
            return _TableSimpleMultiple20!!
        }
        _TableSimpleMultiple20 = ImageVector.Builder(
            name = "TableSimpleMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(6f)
                verticalLineTo(2f)
                horizontalLineTo(4.5f)
                close()
                moveTo(2f, 12.5f)
                verticalLineTo(9f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(6f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 12.5f)
                close()
                moveTo(9f, 15f)
                verticalLineTo(9f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(3.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(9f)
                close()
                moveToRelative(6f, -10.5f)
                verticalLineTo(8f)
                horizontalLineTo(9f)
                verticalLineTo(2f)
                horizontalLineToRelative(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 4.5f)
                close()
                moveTo(7.5f, 18f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.45f, -2f)
                horizontalLineToRelative(7.45f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineTo(5.05f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2f, 2.45f)
                verticalLineToRelative(5.75f)
                arcTo(4.75f, 4.75f, 0f, false, true, 13.25f, 18f)
                horizontalLineTo(7.5f)
                close()
            }
        }.build()
        return _TableSimpleMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _TableSimpleMultiple20: ImageVector? = null
