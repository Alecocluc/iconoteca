package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.BurstMode: ImageVector
    get() {
        if (_BurstMode != null) {
            return _BurstMode!!
        }
        _BurstMode = ImageVector.Builder(
            name = "BurstMode",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(14f)
                horizontalLineTo(1f)
                verticalLineTo(5f)
                close()
                moveToRelative(4f, 0f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(14f)
                horizontalLineTo(5f)
                verticalLineTo(5f)
                close()
                moveToRelative(18f, 0f)
                horizontalLineTo(9f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(14f)
                verticalLineTo(5f)
                close()
                moveTo(11f, 17f)
                lineToRelative(2.5f, -3.15f)
                lineTo(15.29f, 16f)
                lineToRelative(2.5f, -3.22f)
                lineTo(21f, 17f)
                horizontalLineTo(11f)
                close()
            }
        }.build()
        return _BurstMode!!
    }

@Suppress("ObjectPropertyName")
private var _BurstMode: ImageVector? = null
