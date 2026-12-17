package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Warehouse: ImageVector
    get() {
        if (_Warehouse != null) {
            return _Warehouse!!
        }
        _Warehouse = ImageVector.Builder(
            name = "Warehouse",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 184f)
                horizontalLineToRelative(-8f)
                verticalLineTo(57.9f)
                lineToRelative(9.67f, -2.08f)
                arcToRelative(8f, 8f, 0f, true, false, -3.35f, -15.64f)
                lineToRelative(-224f, 48f)
                arcTo(8f, 8f, 0f, false, false, 16f, 104f)
                arcToRelative(8.16f, 8.16f, 0f, false, false, 1.69f, -0.18f)
                lineTo(24f, 102.47f)
                verticalLineTo(184f)
                horizontalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(240f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(-56f, 0f)
                horizontalLineTo(72f)
                verticalLineTo(168f)
                horizontalLineTo(184f)
                close()
                moveToRelative(0f, -32f)
                horizontalLineTo(72f)
                verticalLineTo(136f)
                horizontalLineTo(184f)
                close()
            }
        }.build()
        return _Warehouse!!
    }

@Suppress("ObjectPropertyName")
private var _Warehouse: ImageVector? = null
