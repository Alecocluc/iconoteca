package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.BackHand: ImageVector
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
                moveTo(13f, 24f)
                curveToRelative(-3.26f, 0f, -6.19f, -1.99f, -7.4f, -5.02f)
                lineToRelative(-3.03f, -7.61f)
                arcToRelative(1f, 1f, 0f, false, true, 1.24f, -1.32f)
                lineToRelative(0.79f, 0.26f)
                curveToRelative(0.56f, 0.18f, 1.02f, 0.61f, 1.24f, 1.16f)
                lineTo(7.25f, 15f)
                horizontalLineTo(8f)
                verticalLineTo(3.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                verticalLineTo(12f)
                horizontalLineToRelative(1f)
                verticalLineTo(1.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                verticalLineTo(12f)
                horizontalLineToRelative(1f)
                verticalLineTo(2.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                verticalLineTo(12f)
                horizontalLineToRelative(1f)
                verticalLineTo(5.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                verticalLineTo(16f)
                curveToRelative(0f, 4.42f, -3.58f, 8f, -8f, 8f)
                close()
            }
        }.build()
        return _BackHand!!
    }

@Suppress("ObjectPropertyName")
private var _BackHand: ImageVector? = null
