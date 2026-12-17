package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableStackLeft28: ImageVector
    get() {
        if (_TableStackLeft28 != null) {
            return _TableStackLeft28!!
        }
        _TableStackLeft28 = ImageVector.Builder(
            name = "TableStackLeft28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(20.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(3.75f)
                close()
                moveTo(17f, 25f)
                horizontalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-5.5f)
                horizontalLineToRelative(6f)
                verticalLineTo(25f)
                close()
                moveToRelative(4.25f, 0f)
                horizontalLineTo(18.5f)
                verticalLineToRelative(-6.5f)
                horizontalLineTo(25f)
                verticalLineToRelative(2.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 21.25f, 25f)
                close()
                moveTo(25f, 11f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-6.5f)
                verticalLineToRelative(-6f)
                horizontalLineTo(25f)
                close()
                moveToRelative(0f, -4.25f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(-6.5f)
                verticalLineTo(3f)
                horizontalLineToRelative(2.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 25f, 6.75f)
                close()
                moveTo(11f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(6.5f)
                horizontalLineToRelative(-6f)
                verticalLineTo(4f)
                close()
                moveToRelative(6f, 13f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6f)
                close()
            }
        }.build()
        return _TableStackLeft28!!
    }

@Suppress("ObjectPropertyName")
private var _TableStackLeft28: ImageVector? = null
