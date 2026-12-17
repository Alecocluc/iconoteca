package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.InsertPageBreak: ImageVector
    get() {
        if (_InsertPageBreak != null) {
            return _InsertPageBreak!!
        }
        _InsertPageBreak = ImageVector.Builder(
            name = "InsertPageBreak",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 17f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(5f)
                horizontalLineTo(4f)
                close()
                moveToRelative(16f, -9f)
                lineToRelative(-6f, -6f)
                horizontalLineTo(4.01f)
                lineTo(4f, 11f)
                horizontalLineToRelative(16f)
                verticalLineTo(8f)
                close()
                moveToRelative(-7f, 1f)
                verticalLineTo(3.5f)
                lineTo(18.5f, 9f)
                horizontalLineTo(13f)
                close()
                moveToRelative(-4f, 4f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                horizontalLineTo(9f)
                close()
                moveToRelative(8f, 0f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-6f)
                close()
                moveTo(1f, 13f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                horizontalLineTo(1f)
                close()
            }
        }.build()
        return _InsertPageBreak!!
    }

@Suppress("ObjectPropertyName")
private var _InsertPageBreak: ImageVector? = null
