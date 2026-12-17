package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.FastForward: ImageVector
    get() {
        if (_FastForward != null) {
            return _FastForward!!
        }
        _FastForward = ImageVector.Builder(
            name = "FastForward",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(15f, 9.86f)
                verticalLineToRelative(4.28f)
                lineTo(18.03f, 12f)
                close()
                moveToRelative(-9f, 0f)
                verticalLineToRelative(4.28f)
                lineTo(9.03f, 12f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(4f, 18f)
                lineToRelative(8.5f, -6f)
                lineTo(4f, 6f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(2f, -8.14f)
                lineTo(9.03f, 12f)
                lineTo(6f, 14.14f)
                verticalLineTo(9.86f)
                close()
                moveTo(21.5f, 12f)
                lineTo(13f, 6f)
                verticalLineToRelative(12f)
                lineToRelative(8.5f, -6f)
                close()
                moveTo(15f, 9.86f)
                lineTo(18.03f, 12f)
                lineTo(15f, 14.14f)
                verticalLineTo(9.86f)
                close()
            }
        }.build()
        return _FastForward!!
    }

@Suppress("ObjectPropertyName")
private var _FastForward: ImageVector? = null
