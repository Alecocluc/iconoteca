package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Unpublished: ImageVector
    get() {
        if (_Unpublished != null) {
            return _Unpublished!!
        }
        _Unpublished = ImageVector.Builder(
            name = "Unpublished",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.19f, 21.19f)
                lineTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                lineToRelative(2.27f, 2.27f)
                arcTo(9.91f, 9.91f, 0f, false, false, 2f, 12f)
                curveToRelative(0f, 5.52f, 4.48f, 10f, 10f, 10f)
                curveToRelative(2.04f, 0f, 3.93f, -0.61f, 5.51f, -1.66f)
                lineToRelative(2.27f, 2.27f)
                lineToRelative(1.41f, -1.42f)
                close()
                moveToRelative(-10.6f, -4.59f)
                lineToRelative(-4.24f, -4.24f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(2.83f, 2.83f)
                lineToRelative(0.18f, -0.18f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(-1.59f, 1.59f)
                close()
                moveToRelative(3f, -5.84f)
                lineToRelative(-7.1f, -7.1f)
                arcTo(9.91f, 9.91f, 0f, false, true, 12f, 2f)
                curveToRelative(5.52f, 0f, 10f, 4.48f, 10f, 10f)
                curveToRelative(0f, 2.04f, -0.61f, 3.93f, -1.66f, 5.51f)
                lineTo(15f, 12.17f)
                lineToRelative(2.65f, -2.65f)
                lineToRelative(-1.41f, -1.41f)
                lineToRelative(-2.65f, 2.65f)
                close()
            }
        }.build()
        return _Unpublished!!
    }

@Suppress("ObjectPropertyName")
private var _Unpublished: ImageVector? = null
