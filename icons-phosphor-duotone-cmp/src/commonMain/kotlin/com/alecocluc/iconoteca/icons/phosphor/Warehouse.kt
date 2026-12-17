package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Warehouse: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(184f, 128f)
                verticalLineToRelative(64f)
                horizontalLineTo(72f)
                verticalLineTo(128f)
                close()
            }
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
                moveTo(40f, 99f)
                lineTo(216f, 61.33f)
                verticalLineTo(184f)
                horizontalLineTo(192f)
                verticalLineTo(128f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(56f)
                horizontalLineTo(40f)
                close()
                moveToRelative(136f, 53f)
                horizontalLineTo(80f)
                verticalLineTo(136f)
                horizontalLineToRelative(96f)
                close()
                moveTo(80f, 168f)
                horizontalLineToRelative(96f)
                verticalLineToRelative(16f)
                horizontalLineTo(80f)
                close()
            }
        }.build()
        return _Warehouse!!
    }

@Suppress("ObjectPropertyName")
private var _Warehouse: ImageVector? = null
