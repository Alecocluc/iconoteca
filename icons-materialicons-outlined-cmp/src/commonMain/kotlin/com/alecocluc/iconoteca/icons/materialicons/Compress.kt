package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Compress: ImageVector
    get() {
        if (_Compress != null) {
            return _Compress!!
        }
        _Compress = ImageVector.Builder(
            name = "Compress",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 9f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(16f)
                verticalLineTo(9f)
                horizontalLineTo(4f)
                close()
                moveToRelative(12f, -5f)
                lineToRelative(-1.41f, -1.41f)
                lineTo(13f, 4.17f)
                verticalLineTo(1f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(3.19f)
                lineTo(9.39f, 2.61f)
                lineTo(8f, 4f)
                lineToRelative(4f, 4f)
                lineToRelative(4f, -4f)
                close()
                moveTo(4f, 14f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-2f)
                horizontalLineTo(4f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(4f, 5f)
                lineToRelative(1.39f, 1.39f)
                lineTo(11f, 18.81f)
                verticalLineTo(22f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-3.17f)
                lineToRelative(1.59f, 1.59f)
                lineTo(16f, 19f)
                lineToRelative(-4f, -4f)
                lineToRelative(-4f, 4f)
                close()
            }
        }.build()
        return _Compress!!
    }

@Suppress("ObjectPropertyName")
private var _Compress: ImageVector? = null
