package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Swap: ImageVector
    get() {
        if (_Swap != null) {
            return _Swap!!
        }
        _Swap = ImageVector.Builder(
            name = "Swap",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228f, 48f)
                verticalLineTo(152f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(112.92f)
                arcToRelative(12f, 12f, 0f, false, true, -17.41f, 16.49f)
                lineToRelative(-20f, -20f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -17f)
                lineToRelative(20f, -20f)
                arcTo(12f, 12f, 0f, false, true, 112.92f, 148f)
                horizontalLineTo(204f)
                verticalLineTo(52f)
                horizontalLineTo(100f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, true, 96f, 28f)
                horizontalLineTo(208f)
                arcTo(20f, 20f, 0f, false, true, 228f, 48f)
                close()
                moveTo(168f, 192f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                horizontalLineTo(52f)
                verticalLineTo(108f)
                horizontalLineToRelative(91.08f)
                arcToRelative(12f, 12f, 0f, false, false, 17.41f, 16.49f)
                lineToRelative(20f, -20f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -17f)
                lineToRelative(-20f, -20f)
                arcTo(12f, 12f, 0f, false, false, 143.08f, 84f)
                horizontalLineTo(48f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(160f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineToRelative(-4f)
                arcTo(12f, 12f, 0f, false, false, 168f, 192f)
                close()
            }
        }.build()
        return _Swap!!
    }

@Suppress("ObjectPropertyName")
private var _Swap: ImageVector? = null
