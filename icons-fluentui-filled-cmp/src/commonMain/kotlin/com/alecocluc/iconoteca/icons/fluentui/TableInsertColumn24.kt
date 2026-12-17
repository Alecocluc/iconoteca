package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableInsertColumn24: ImageVector
    get() {
        if (_TableInsertColumn24 != null) {
            return _TableInsertColumn24!!
        }
        _TableInsertColumn24 = ImageVector.Builder(
            name = "TableInsertColumn24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 3.75f)
                verticalLineToRelative(16.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveTo(16f, 5.25f)
                curveTo(16f, 4.01f, 15.1f, 3f, 14f, 3f)
                horizontalLineToRelative(-4f)
                curveTo(8.9f, 3f, 8f, 4f, 8f, 5.25f)
                verticalLineTo(8f)
                horizontalLineToRelative(8f)
                verticalLineTo(5.25f)
                close()
                moveTo(8f, 14.5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(5f)
                horizontalLineTo(8f)
                close()
                moveTo(8f, 16f)
                verticalLineToRelative(2.75f)
                curveToRelative(0f, 1.24f, 0.9f, 2.25f, 2f, 2.25f)
                horizontalLineToRelative(4f)
                curveToRelative(1.1f, 0f, 2f, -1f, 2f, -2.25f)
                verticalLineTo(16f)
                horizontalLineTo(8f)
                close()
                moveToRelative(13f, 4.25f)
                verticalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(16.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                close()
            }
        }.build()
        return _TableInsertColumn24!!
    }

@Suppress("ObjectPropertyName")
private var _TableInsertColumn24: ImageVector? = null
