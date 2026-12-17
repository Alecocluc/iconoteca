package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.InsertPageBreak: ImageVector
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
                moveTo(4f, 20f)
                curveToRelative(0f, 1.1f, 0.89f, 2f, 1.99f, 2f)
                horizontalLineTo(18f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-3f)
                horizontalLineTo(4f)
                verticalLineToRelative(3f)
                close()
                moveTo(20f, 8f)
                lineToRelative(-6f, -6f)
                horizontalLineTo(6f)
                curveToRelative(-1.1f, 0f, -1.99f, 0.9f, -1.99f, 2f)
                verticalLineToRelative(7f)
                horizontalLineTo(20f)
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
