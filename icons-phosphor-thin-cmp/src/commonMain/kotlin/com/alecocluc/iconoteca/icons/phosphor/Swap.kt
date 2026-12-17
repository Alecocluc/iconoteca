package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Swap: ImageVector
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
                moveTo(220f, 48f)
                verticalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(89.66f)
                lineToRelative(17.17f, 17.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineToRelative(-24f, -24f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -5.66f)
                lineToRelative(24f, -24f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 5.66f)
                lineTo(89.66f, 156f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(8f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, true, 96f, 36f)
                horizontalLineTo(208f)
                arcTo(12f, 12f, 0f, false, true, 220f, 48f)
                close()
                moveTo(168f, 196f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(8f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(166.34f)
                lineToRelative(-17.17f, 17.17f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.66f)
                lineToRelative(24f, -24f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -5.66f)
                lineToRelative(-24f, -24f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                lineTo(166.34f, 92f)
                horizontalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(160f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineToRelative(-8f)
                arcTo(4f, 4f, 0f, false, false, 168f, 196f)
                close()
            }
        }.build()
        return _Swap!!
    }

@Suppress("ObjectPropertyName")
private var _Swap: ImageVector? = null
