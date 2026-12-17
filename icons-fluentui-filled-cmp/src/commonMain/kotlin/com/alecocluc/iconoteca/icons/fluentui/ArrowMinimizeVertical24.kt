package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowMinimizeVertical24: ImageVector
    get() {
        if (_ArrowMinimizeVertical24 != null) {
            return _ArrowMinimizeVertical24!!
        }
        _ArrowMinimizeVertical24 = ImageVector.Builder(
            name = "ArrowMinimizeVertical24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.8f, 18.7f)
                arcToRelative(1f, 1f, 0f, true, false, 1.4f, -1.4f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(1f, 1f, 0f, true, false, 1.4f, 1.4f)
                lineToRelative(0.8f, -0.79f)
                verticalLineTo(21f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-3.09f)
                lineToRelative(0.8f, 0.8f)
                close()
                moveTo(4f, 12f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(14f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(9f, -9f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(3.09f)
                lineToRelative(-0.8f, -0.8f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -1.42f)
                lineToRelative(-0.8f, 0.8f)
                verticalLineTo(3f)
                close()
            }
        }.build()
        return _ArrowMinimizeVertical24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowMinimizeVertical24: ImageVector? = null
