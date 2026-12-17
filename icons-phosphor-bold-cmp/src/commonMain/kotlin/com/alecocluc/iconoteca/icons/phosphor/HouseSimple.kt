package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.HouseSimple: ImageVector
    get() {
        if (_HouseSimple != null) {
            return _HouseSimple!!
        }
        _HouseSimple = ImageVector.Builder(
            name = "HouseSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(221.56f, 100.85f)
                lineTo(141.61f, 25.38f)
                lineToRelative(-0.16f, -0.15f)
                arcToRelative(19.93f, 19.93f, 0f, false, false, -26.91f, 0f)
                lineToRelative(-0.17f, 0.15f)
                lineTo(34.44f, 100.85f)
                arcTo(20.07f, 20.07f, 0f, false, false, 28f, 115.55f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(115.55f)
                arcTo(20.07f, 20.07f, 0f, false, false, 221.56f, 100.85f)
                close()
                moveTo(204f, 204f)
                horizontalLineTo(52f)
                verticalLineTo(117.28f)
                lineToRelative(76f, -71.75f)
                lineToRelative(76f, 71.75f)
                close()
            }
        }.build()
        return _HouseSimple!!
    }

@Suppress("ObjectPropertyName")
private var _HouseSimple: ImageVector? = null
