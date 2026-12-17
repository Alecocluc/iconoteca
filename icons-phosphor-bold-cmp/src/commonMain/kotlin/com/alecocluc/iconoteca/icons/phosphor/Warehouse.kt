package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Warehouse: ImageVector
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
                moveTo(240f, 180f)
                horizontalLineToRelative(-4f)
                verticalLineTo(61.13f)
                lineToRelative(6.51f, -1.39f)
                arcToRelative(12f, 12f, 0f, true, false, -5f, -23.47f)
                lineToRelative(-224f, 48f)
                arcTo(12f, 12f, 0f, false, false, 16f, 108f)
                arcToRelative(12.21f, 12.21f, 0f, false, false, 2.53f, -0.26f)
                lineToRelative(1.48f, -0.32f)
                verticalLineTo(180f)
                horizontalLineTo(16f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(240f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(44f, 102.27f)
                lineToRelative(168f, -36f)
                verticalLineTo(180f)
                horizontalLineTo(192f)
                verticalLineTo(120f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(76f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(60f)
                horizontalLineTo(44f)
                close()
                moveTo(168f, 144f)
                horizontalLineTo(88f)
                verticalLineTo(132f)
                horizontalLineToRelative(80f)
                close()
                moveTo(88f, 168f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(12f)
                horizontalLineTo(88f)
                close()
            }
        }.build()
        return _Warehouse!!
    }

@Suppress("ObjectPropertyName")
private var _Warehouse: ImageVector? = null
