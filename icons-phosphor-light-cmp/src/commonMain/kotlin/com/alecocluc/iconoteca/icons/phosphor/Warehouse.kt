package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Warehouse: ImageVector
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
                moveTo(240f, 186f)
                horizontalLineTo(230f)
                verticalLineTo(56.28f)
                lineToRelative(11.26f, -2.41f)
                arcToRelative(6f, 6f, 0f, true, false, -2.52f, -11.74f)
                lineToRelative(-224f, 48f)
                arcToRelative(6f, 6f, 0f, false, false, 2.52f, 11.74f)
                lineTo(26f, 100f)
                verticalLineToRelative(86f)
                horizontalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(240f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(38f, 97.42f)
                lineTo(218f, 58.85f)
                verticalLineTo(186f)
                horizontalLineTo(190f)
                verticalLineTo(128f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(58f)
                horizontalLineTo(38f)
                close()
                moveTo(178f, 154f)
                horizontalLineTo(78f)
                verticalLineTo(134f)
                horizontalLineTo(178f)
                close()
                moveTo(78f, 166f)
                horizontalLineTo(178f)
                verticalLineToRelative(20f)
                horizontalLineTo(78f)
                close()
            }
        }.build()
        return _Warehouse!!
    }

@Suppress("ObjectPropertyName")
private var _Warehouse: ImageVector? = null
