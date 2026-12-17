package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Emergency: ImageVector
    get() {
        if (_Emergency != null) {
            return _Emergency!!
        }
        _Emergency = ImageVector.Builder(
            name = "Emergency",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(20.79f, 9.23f)
                lineToRelative(-2f, -3.46f)
                lineTo(14f, 8.54f)
                verticalLineTo(3f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(5.54f)
                lineTo(5.21f, 5.77f)
                lineToRelative(-2f, 3.46f)
                lineTo(8f, 12f)
                lineToRelative(-4.79f, 2.77f)
                lineToRelative(2f, 3.46f)
                lineTo(10f, 15.46f)
                verticalLineTo(21f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-5.54f)
                lineToRelative(4.79f, 2.77f)
                lineToRelative(2f, -3.46f)
                lineTo(16f, 12f)
                close()
            }
        }.build()
        return _Emergency!!
    }

@Suppress("ObjectPropertyName")
private var _Emergency: ImageVector? = null
