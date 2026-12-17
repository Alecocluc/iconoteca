package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.OndemandVideo: ImageVector
    get() {
        if (_OndemandVideo != null) {
            return _OndemandVideo!!
        }
        _OndemandVideo = ImageVector.Builder(
            name = "OndemandVideo",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 3f)
                horizontalLineTo(1f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(6.99f)
                lineTo(23f, 3f)
                close()
                moveToRelative(-2f, 14f)
                horizontalLineTo(3f)
                verticalLineTo(5f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(-5f, -6f)
                lineToRelative(-7f, 4f)
                verticalLineTo(7f)
                lineToRelative(7f, 4f)
                close()
            }
        }.build()
        return _OndemandVideo!!
    }

@Suppress("ObjectPropertyName")
private var _OndemandVideo: ImageVector? = null
