package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.HouseSimple: ImageVector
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
                moveTo(217.47f, 105.23f)
                lineToRelative(-80f, -75.49f)
                lineToRelative(-0.09f, -0.08f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, -18.83f, 0f)
                lineToRelative(-0.09f, 0.08f)
                lineToRelative(-80f, 75.5f)
                arcTo(14f, 14f, 0f, false, false, 34f, 115.55f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(115.55f)
                arcTo(14.06f, 14.06f, 0f, false, false, 217.47f, 105.23f)
                close()
                moveTo(210f, 208f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(115.55f)
                arcToRelative(2f, 2f, 0f, false, true, 0.65f, -1.48f)
                lineToRelative(0.09f, -0.08f)
                lineToRelative(79.94f, -75.48f)
                arcToRelative(2f, 2f, 0f, false, true, 2.63f, 0f)
                lineTo(209.26f, 114f)
                lineToRelative(0.08f, 0.08f)
                arcToRelative(2f, 2f, 0f, false, true, 0.66f, 1.48f)
                close()
            }
        }.build()
        return _HouseSimple!!
    }

@Suppress("ObjectPropertyName")
private var _HouseSimple: ImageVector? = null
