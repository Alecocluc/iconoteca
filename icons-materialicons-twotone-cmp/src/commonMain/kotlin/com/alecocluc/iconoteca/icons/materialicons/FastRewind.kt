package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.FastRewind: ImageVector
    get() {
        if (_FastRewind != null) {
            return _FastRewind!!
        }
        _FastRewind = ImageVector.Builder(
            name = "FastRewind",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(9f, 14.14f)
                verticalLineTo(9.86f)
                lineTo(5.97f, 12f)
                close()
                moveToRelative(9f, 0f)
                verticalLineTo(9.86f)
                lineTo(14.97f, 12f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(11f, 6f)
                lineToRelative(-8.5f, 6f)
                lineToRelative(8.5f, 6f)
                verticalLineTo(6f)
                close()
                moveToRelative(-2f, 8.14f)
                lineTo(5.97f, 12f)
                lineTo(9f, 9.86f)
                verticalLineToRelative(4.28f)
                close()
                moveTo(20f, 6f)
                lineToRelative(-8.5f, 6f)
                lineToRelative(8.5f, 6f)
                verticalLineTo(6f)
                close()
                moveToRelative(-2f, 8.14f)
                lineTo(14.97f, 12f)
                lineTo(18f, 9.86f)
                verticalLineToRelative(4.28f)
                close()
            }
        }.build()
        return _FastRewind!!
    }

@Suppress("ObjectPropertyName")
private var _FastRewind: ImageVector? = null
