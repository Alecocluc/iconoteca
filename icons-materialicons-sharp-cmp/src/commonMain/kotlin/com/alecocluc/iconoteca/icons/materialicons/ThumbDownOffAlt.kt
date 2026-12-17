package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.ThumbDownOffAlt: ImageVector
    get() {
        if (_ThumbDownOffAlt != null) {
            return _ThumbDownOffAlt!!
        }
        _ThumbDownOffAlt = ImageVector.Builder(
            name = "ThumbDownOffAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 3f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(-4f)
                close()
                moveTo(1f, 11.6f)
                verticalLineTo(16f)
                horizontalLineToRelative(8.31f)
                lineToRelative(-1.12f, 5.38f)
                lineTo(9.83f, 23f)
                lineTo(17f, 15.82f)
                verticalLineTo(3f)
                horizontalLineTo(4.69f)
                lineTo(1f, 11.6f)
                close()
                moveTo(15f, 5f)
                verticalLineToRelative(9.99f)
                lineToRelative(-4.34f, 4.35f)
                lineToRelative(0.61f, -2.93f)
                lineToRelative(0.5f, -2.41f)
                horizontalLineTo(3f)
                verticalLineToRelative(-1.99f)
                lineTo(6.01f, 5f)
                horizontalLineTo(15f)
                close()
            }
        }.build()
        return _ThumbDownOffAlt!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbDownOffAlt: ImageVector? = null
