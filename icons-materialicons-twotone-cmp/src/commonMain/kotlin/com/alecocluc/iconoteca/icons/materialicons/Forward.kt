package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Forward: ImageVector
    get() {
        if (_Forward != null) {
            return _Forward!!
        }
        _Forward = ImageVector.Builder(
            name = "Forward",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(14f, 14f)
                verticalLineToRelative(1.17f)
                lineTo(17.17f, 12f)
                lineTo(14f, 8.83f)
                verticalLineTo(10f)
                horizontalLineTo(6f)
                verticalLineToRelative(4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(20f, 12f)
                lineToRelative(-8f, -8f)
                verticalLineToRelative(4f)
                horizontalLineTo(4f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(4f)
                lineToRelative(8f, -8f)
                close()
                moveTo(6f, 14f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(8f)
                verticalLineTo(8.83f)
                lineTo(17.17f, 12f)
                lineTo(14f, 15.17f)
                verticalLineTo(14f)
                horizontalLineTo(6f)
                close()
            }
        }.build()
        return _Forward!!
    }

@Suppress("ObjectPropertyName")
private var _Forward: ImageVector? = null
