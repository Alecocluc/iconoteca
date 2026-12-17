package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Wheelchair: ImageVector
    get() {
        if (_Wheelchair != null) {
            return _Wheelchair!!
        }
        _Wheelchair = ImageVector.Builder(
            name = "Wheelchair",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(250.53f, 199.59f)
                lineToRelative(-24f, 8f)
                arcToRelative(8f, 8f, 0f, false, true, -9.69f, -4f)
                lineTo(187.05f, 144f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(106.34f)
                arcTo(56f, 56f, 0f, false, false, 112f, 216f)
                curveToRelative(25.91f, 0f, 50.09f, -18.05f, 56.25f, -42f)
                arcToRelative(8f, 8f, 0f, true, true, 15.5f, 4f)
                curveToRelative(-8.06f, 31.3f, -38.23f, 54f, -71.75f, 54f)
                arcTo(72f, 72f, 0f, false, true, 96f, 89.81f)
                verticalLineToRelative(-19f)
                arcToRelative(28f, 28f, 0f, true, true, 16f, 0f)
                verticalLineTo(88f)
                horizontalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(112f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, true, 7.15f, 4.42f)
                lineToRelative(28.9f, 57.8f)
                lineToRelative(17.42f, -5.81f)
                arcToRelative(8f, 8f, 0f, false, true, 5.06f, 15.18f)
                close()
            }
        }.build()
        return _Wheelchair!!
    }

@Suppress("ObjectPropertyName")
private var _Wheelchair: ImageVector? = null
