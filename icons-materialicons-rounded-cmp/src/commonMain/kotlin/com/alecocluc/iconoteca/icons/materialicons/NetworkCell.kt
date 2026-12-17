package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.NetworkCell: ImageVector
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
                moveTo(4.41f, 22f)
                horizontalLineTo(21f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineTo(4.41f)
                curveToRelative(0f, -0.89f, -1.08f, -1.34f, -1.71f, -0.71f)
                lineTo(3.71f, 20.29f)
                curveToRelative(-0.63f, 0.63f, -0.19f, 1.71f, 0.7f, 1.71f)
                close()
                moveTo(20f, 20f)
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
