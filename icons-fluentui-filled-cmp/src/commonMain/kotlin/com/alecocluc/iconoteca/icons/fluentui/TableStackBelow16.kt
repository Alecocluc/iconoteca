package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableStackBelow16: ImageVector
    get() {
        if (_TableStackBelow16 != null) {
            return _TableStackBelow16!!
        }
        _TableStackBelow16 = ImageVector.Builder(
            name = "TableStackBelow16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(11f)
                close()
                moveTo(5f, 10f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(1f, 0f)
                horizontalLineToRelative(4f)
                verticalLineTo(6f)
                horizontalLineTo(6f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(8f, -4f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(11f)
                verticalLineTo(6f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(-3f, -1f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineTo(11f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(-1f, -3f)
                horizontalLineTo(6f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(4f)
                verticalLineTo(2f)
                close()
                moveTo(4.5f, 2f)
                horizontalLineTo(5f)
                verticalLineToRelative(3f)
                horizontalLineTo(2f)
                verticalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                close()
            }
        }.build()
        return _TableStackBelow16!!
    }

@Suppress("ObjectPropertyName")
private var _TableStackBelow16: ImageVector? = null
