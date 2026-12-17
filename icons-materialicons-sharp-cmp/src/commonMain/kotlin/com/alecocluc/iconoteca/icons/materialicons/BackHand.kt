package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.BackHand: ImageVector
    get() {
        if (_BackHand != null) {
            return _BackHand!!
        }
        _BackHand = ImageVector.Builder(
            name = "BackHand",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.21f, 10.47f)
                lineTo(5f, 9.36f)
                lineTo(7.25f, 15f)
                horizontalLineTo(8f)
                verticalLineTo(2f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(1f)
                verticalLineTo(0f)
                horizontalLineTo(14f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(1f)
                verticalLineTo(1.5f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(12f)
                horizontalLineToRelative(1f)
                verticalLineTo(4.5f)
                horizontalLineTo(21f)
                verticalLineTo(16f)
                curveToRelative(0f, 4.42f, -3.58f, 8f, -8f, 8f)
                curveToRelative(-3.26f, 0f, -6.19f, -1.99f, -7.4f, -5.02f)
                lineToRelative(-3.39f, -8.51f)
                close()
            }
        }.build()
        return _BackHand!!
    }

@Suppress("ObjectPropertyName")
private var _BackHand: ImageVector? = null
