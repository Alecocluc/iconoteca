package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ColumnTriple24: ImageVector
    get() {
        if (_ColumnTriple24 != null) {
            return _ColumnTriple24!!
        }
        _ColumnTriple24 = ImageVector.Builder(
            name = "ColumnTriple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 21f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 18.5f)
                verticalLineToRelative(-13f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 3f)
                horizontalLineToRelative(1f)
                arcTo(2.5f, 2.5f, 0f, false, true, 8f, 5.5f)
                verticalLineToRelative(13f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 21f)
                horizontalLineToRelative(-1f)
                close()
                moveToRelative(-1f, -2.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-13f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(13f)
                close()
                moveToRelative(8f, 2.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9f, 18.5f)
                verticalLineToRelative(-13f)
                arcTo(2.5f, 2.5f, 0f, false, true, 11.5f, 3f)
                horizontalLineToRelative(1f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 5.5f)
                verticalLineToRelative(13f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-1f)
                close()
                moveToRelative(-1f, -2.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-13f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(13f)
                close()
                moveToRelative(5.5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, 2.5f)
                horizontalLineToRelative(1f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-13f)
                arcTo(2.5f, 2.5f, 0f, false, false, 19.5f, 3f)
                horizontalLineToRelative(-1f)
                arcTo(2.5f, 2.5f, 0f, false, false, 16f, 5.5f)
                verticalLineToRelative(13f)
                close()
                moveToRelative(2.5f, 1f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-13f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(13f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-1f)
                close()
            }
        }.build()
        return _ColumnTriple24!!
    }

@Suppress("ObjectPropertyName")
private var _ColumnTriple24: ImageVector? = null
