package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.FlashAuto: ImageVector
    get() {
        if (_FlashAuto != null) {
            return _FlashAuto!!
        }
        _FlashAuto = ImageVector.Builder(
            name = "FlashAuto",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 2f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(9f)
                lineToRelative(7f, -12f)
                horizontalLineTo(9f)
                lineToRelative(4f, -9f)
                horizontalLineTo(3f)
                close()
                moveToRelative(16f, 0f)
                horizontalLineToRelative(-2f)
                lineToRelative(-3.2f, 9f)
                horizontalLineToRelative(1.9f)
                lineToRelative(0.7f, -2f)
                horizontalLineToRelative(3.2f)
                lineToRelative(0.7f, 2f)
                horizontalLineToRelative(1.9f)
                lineTo(19f, 2f)
                close()
                moveToRelative(-2.15f, 5.65f)
                lineTo(18f, 4f)
                lineToRelative(1.15f, 3.65f)
                horizontalLineToRelative(-2.3f)
                close()
            }
        }.build()
        return _FlashAuto!!
    }

@Suppress("ObjectPropertyName")
private var _FlashAuto: ImageVector? = null
