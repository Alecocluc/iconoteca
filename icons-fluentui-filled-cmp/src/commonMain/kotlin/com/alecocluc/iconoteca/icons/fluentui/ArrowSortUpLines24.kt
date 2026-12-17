package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowSortUpLines24: ImageVector
    get() {
        if (_ArrowSortUpLines24 != null) {
            return _ArrowSortUpLines24!!
        }
        _ArrowSortUpLines24 = ImageVector.Builder(
            name = "ArrowSortUpLines24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 21f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(5.41f)
                lineToRelative(-1.8f, 1.8f)
                arcToRelative(1f, 1f, 0f, true, true, -1.4f, -1.42f)
                lineToRelative(3.5f, -3.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                lineToRelative(3.5f, 3.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 1.42f)
                lineTo(18f, 5.4f)
                verticalLineTo(21f)
                close()
                moveTo(3f, 20f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(3f)
                close()
                moveToRelative(3f, -5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                close()
                moveToRelative(5f, -3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-2f)
                close()
            }
        }.build()
        return _ArrowSortUpLines24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSortUpLines24: ImageVector? = null
