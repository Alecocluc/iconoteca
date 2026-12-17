package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.RoundaboutRight: ImageVector
    get() {
        if (_RoundaboutRight != null) {
            return _RoundaboutRight!!
        }
        _RoundaboutRight = ImageVector.Builder(
            name = "RoundaboutRight",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.92f, 8f)
                curveTo(13.44f, 5.16f, 10.97f, 3f, 8f, 3f)
                curveTo(4.69f, 3f, 2f, 5.69f, 2f, 9f)
                curveToRelative(0f, 2.97f, 2.16f, 5.44f, 5f, 5.92f)
                verticalLineTo(21f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-6.09f)
                curveToRelative(0f, -0.98f, -0.71f, -1.8f, -1.67f, -1.97f)
                arcToRelative(3.999f, 3.999f, 0f, true, true, 4.61f, -4.61f)
                curveToRelative(0.17f, 0.96f, 0.99f, 1.67f, 1.97f, 1.67f)
                horizontalLineToRelative(4.26f)
                lineToRelative(-1.59f, 1.59f)
                lineTo(18f, 13f)
                lineToRelative(4f, -4f)
                lineToRelative(-4f, -4f)
                lineToRelative(-1.41f, 1.41f)
                lineTo(18.17f, 8f)
                horizontalLineToRelative(-4.25f)
                close()
            }
        }.build()
        return _RoundaboutRight!!
    }

@Suppress("ObjectPropertyName")
private var _RoundaboutRight: ImageVector? = null
