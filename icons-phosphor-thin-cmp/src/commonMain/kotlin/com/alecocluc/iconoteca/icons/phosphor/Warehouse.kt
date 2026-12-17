package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Warehouse: ImageVector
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
                moveTo(240f, 188f)
                horizontalLineTo(228f)
                verticalLineTo(54.66f)
                lineToRelative(12.84f, -2.75f)
                arcToRelative(4f, 4f, 0f, true, false, -1.68f, -7.82f)
                lineToRelative(-224f, 48f)
                arcTo(4f, 4f, 0f, false, false, 16f, 100f)
                arcToRelative(4.07f, 4.07f, 0f, false, false, 0.84f, -0.09f)
                lineTo(28f, 97.52f)
                verticalLineTo(188f)
                horizontalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(240f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(36f, 95.81f)
                lineTo(220f, 56.38f)
                verticalLineTo(188f)
                horizontalLineTo(188f)
                verticalLineTo(128f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(60f)
                horizontalLineTo(36f)
                close()
                moveTo(180f, 156f)
                horizontalLineTo(76f)
                verticalLineTo(132f)
                horizontalLineTo(180f)
                close()
                moveTo(76f, 164f)
                horizontalLineTo(180f)
                verticalLineToRelative(24f)
                horizontalLineTo(76f)
                close()
            }
        }.build()
        return _Warehouse!!
    }

@Suppress("ObjectPropertyName")
private var _Warehouse: ImageVector? = null
