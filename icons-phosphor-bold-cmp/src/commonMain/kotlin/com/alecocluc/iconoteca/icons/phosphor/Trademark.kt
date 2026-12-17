package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Trademark: ImageVector
    get() {
        if (_Trademark != null) {
            return _Trademark!!
        }
        _Trademark = ImageVector.Builder(
            name = "Trademark",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(84f, 84f, 0f, true, true, 84f, -84f)
                arcTo(84.09f, 84.09f, 0f, false, true, 128f, 212f)
                close()
                moveToRelative(64f, -104f)
                verticalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(134.09f)
                lineToRelative(-8.19f, 7f)
                arcToRelative(12f, 12f, 0f, false, true, -15.62f, 0f)
                lineToRelative(-8.19f, -7f)
                verticalLineTo(148f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(120f)
                horizontalLineTo(100f)
                verticalLineToRelative(28f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(120f)
                horizontalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(52f)
                arcToRelative(12f, 12f, 0f, false, true, 7.81f, 2.89f)
                lineTo(152f, 116.2f)
                lineToRelative(20.19f, -17.31f)
                arcTo(12f, 12f, 0f, false, true, 192f, 108f)
                close()
            }
        }.build()
        return _Trademark!!
    }

@Suppress("ObjectPropertyName")
private var _Trademark: ImageVector? = null
