package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.NetworkCell: ImageVector
    get() {
        if (_NetworkCell != null) {
            return _NetworkCell!!
        }
        _NetworkCell = ImageVector.Builder(
            name = "NetworkCell",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 22f)
                horizontalLineToRelative(20f)
                verticalLineTo(2f)
                lineTo(2f, 22f)
                close()
                moveToRelative(18f, -2f)
                horizontalLineToRelative(-3f)
                verticalLineTo(9.83f)
                lineToRelative(3f, -3f)
                verticalLineTo(20f)
                close()
            }
        }.build()
        return _NetworkCell!!
    }

@Suppress("ObjectPropertyName")
private var _NetworkCell: ImageVector? = null
