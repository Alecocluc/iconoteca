package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowExpandAll24: ImageVector
    get() {
        if (_ArrowExpandAll24 != null) {
            return _ArrowExpandAll24!!
        }
        _ArrowExpandAll24 = ImageVector.Builder(
            name = "ArrowExpandAll24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(18f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(10f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-8f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveTo(7.7f, 19.7f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineToRelative(-3f, -3f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, -1.4f)
                lineTo(6f, 16.58f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(7.59f)
                lineToRelative(1.3f, -1.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 1.42f)
                lineToRelative(-3f, 3f)
                close()
            }
        }.build()
        return _ArrowExpandAll24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowExpandAll24: ImageVector? = null
