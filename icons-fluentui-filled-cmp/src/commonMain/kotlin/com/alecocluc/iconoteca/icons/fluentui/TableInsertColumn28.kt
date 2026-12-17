package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableInsertColumn28: ImageVector
    get() {
        if (_TableInsertColumn28 != null) {
            return _TableInsertColumn28!!
        }
        _TableInsertColumn28 = ImageVector.Builder(
            name = "TableInsertColumn28",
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
                moveToRelative(20.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(20.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(3.75f)
                close()
                moveTo(11.75f, 3f)
                arcTo(2.75f, 2.75f, 0f, false, false, 9f, 5.75f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(10f)
                verticalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 16.25f, 3f)
                horizontalLineToRelative(-4.5f)
                close()
                moveTo(9f, 17f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(6f)
                horizontalLineTo(9f)
                close()
                moveToRelative(0f, 1.5f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(3.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 16.25f, 25f)
                horizontalLineToRelative(-4.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 9f, 22.25f)
                verticalLineTo(18.5f)
                close()
            }
        }.build()
        return _TableInsertColumn28!!
    }

@Suppress("ObjectPropertyName")
private var _TableInsertColumn28: ImageVector? = null
