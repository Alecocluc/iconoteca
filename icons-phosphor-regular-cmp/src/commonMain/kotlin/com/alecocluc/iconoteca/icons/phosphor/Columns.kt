package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.Columns: ImageVector
    get() {
        if (_Columns != null) {
            return _Columns!!
        }
        _Columns = ImageVector.Builder(
            name = "Columns",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(104f, 32f)
                horizontalLineTo(64f)
                arcTo(16f, 16f, 0f, false, false, 48f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(40f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 104f, 32f)
                close()
                moveToRelative(0f, 176f)
                horizontalLineTo(64f)
                verticalLineTo(48f)
                horizontalLineToRelative(40f)
                close()
                moveTo(192f, 32f)
                horizontalLineTo(152f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(40f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 192f, 32f)
                close()
                moveToRelative(0f, 176f)
                horizontalLineTo(152f)
                verticalLineTo(48f)
                horizontalLineToRelative(40f)
                close()
            }
        }.build()
        return _Columns!!
    }

@Suppress("ObjectPropertyName")
private var _Columns: ImageVector? = null
