package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Circuitry: ImageVector
    get() {
        if (_Circuitry != null) {
            return _Circuitry!!
        }
        _Circuitry = ImageVector.Builder(
            name = "Circuitry",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 28f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 48f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 208f, 28f)
                close()
                moveTo(52f, 52f)
                horizontalLineTo(76f)
                verticalLineTo(152f)
                arcToRelative(20f, 20f, 0f, true, false, 24f, 0f)
                verticalLineTo(125f)
                lineToRelative(40f, 40f)
                verticalLineToRelative(39f)
                horizontalLineTo(52f)
                close()
                moveTo(204f, 204f)
                horizontalLineTo(164f)
                verticalLineTo(160f)
                arcToRelative(12f, 12f, 0f, false, false, -3.51f, -8.49f)
                lineTo(100f, 91f)
                verticalLineTo(52f)
                horizontalLineToRelative(24f)
                verticalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, false, 3.51f, 8.49f)
                lineToRelative(20.71f, 20.7f)
                arcToRelative(20.17f, 20.17f, 0f, true, false, 17f, -17f)
                lineTo(148f, 67f)
                verticalLineTo(52f)
                horizontalLineToRelative(56f)
                close()
            }
        }.build()
        return _Circuitry!!
    }

@Suppress("ObjectPropertyName")
private var _Circuitry: ImageVector? = null
