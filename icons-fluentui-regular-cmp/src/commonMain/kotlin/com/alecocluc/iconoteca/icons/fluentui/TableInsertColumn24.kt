package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TableInsertColumn24: ImageVector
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
                moveTo(14.25f, 3f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-4.5f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineTo(5.25f)
                curveTo(7.5f, 4.01f, 8.5f, 3f, 9.75f, 3f)
                horizontalLineToRelative(4.5f)
                close()
                moveTo(15f, 5.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(6f)
                verticalLineTo(5.25f)
                close()
                moveTo(9f, 14f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-4f)
                horizontalLineTo(9f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(0f, 1.5f)
                verticalLineToRelative(3.25f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(15.5f)
                horizontalLineTo(9f)
                close()
                moveToRelative(12f, 4.75f)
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
