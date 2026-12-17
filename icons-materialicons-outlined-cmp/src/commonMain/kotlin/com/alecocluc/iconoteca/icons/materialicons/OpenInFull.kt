package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.OpenInFull: ImageVector
    get() {
        if (_OpenInFull != null) {
            return _OpenInFull!!
        }
        _OpenInFull = ImageVector.Builder(
            name = "OpenInFull",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 11f)
                verticalLineTo(3f)
                horizontalLineToRelative(-8f)
                lineToRelative(3.29f, 3.29f)
                lineToRelative(-10f, 10f)
                lineTo(3f, 13f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(8f)
                lineToRelative(-3.29f, -3.29f)
                lineToRelative(10f, -10f)
                close()
            }
        }.build()
        return _OpenInFull!!
    }

@Suppress("ObjectPropertyName")
private var _OpenInFull: ImageVector? = null
