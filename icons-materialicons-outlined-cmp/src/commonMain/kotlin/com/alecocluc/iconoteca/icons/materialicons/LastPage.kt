package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.LastPage: ImageVector
    get() {
        if (_LastPage != null) {
            return _LastPage!!
        }
        _LastPage = ImageVector.Builder(
            name = "LastPage",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.59f, 7.41f)
                lineTo(10.18f, 12f)
                lineToRelative(-4.59f, 4.59f)
                lineTo(7f, 18f)
                lineToRelative(6f, -6f)
                lineToRelative(-6f, -6f)
                lineToRelative(-1.41f, 1.41f)
                close()
                moveTo(16f, 6f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(-2f)
                verticalLineTo(6f)
                close()
            }
        }.build()
        return _LastPage!!
    }

@Suppress("ObjectPropertyName")
private var _LastPage: ImageVector? = null
