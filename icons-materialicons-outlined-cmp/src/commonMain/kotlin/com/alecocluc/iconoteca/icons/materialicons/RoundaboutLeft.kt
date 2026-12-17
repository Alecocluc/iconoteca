package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.RoundaboutLeft: ImageVector
    get() {
        if (_RoundaboutLeft != null) {
            return _RoundaboutLeft!!
        }
        _RoundaboutLeft = ImageVector.Builder(
            name = "RoundaboutLeft",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.08f, 8f)
                arcTo(6f, 6f, 0f, false, true, 16f, 3f)
                curveToRelative(3.31f, 0f, 6f, 2.69f, 6f, 6f)
                curveToRelative(0f, 2.97f, -2.16f, 5.44f, -5f, 5.92f)
                verticalLineTo(21f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-6.09f)
                curveToRelative(0f, -0.98f, 0.71f, -1.8f, 1.67f, -1.97f)
                arcToRelative(3.999f, 3.999f, 0f, true, false, -4.61f, -4.61f)
                curveToRelative(-0.17f, 0.96f, -0.99f, 1.67f, -1.97f, 1.67f)
                horizontalLineTo(5.83f)
                lineToRelative(1.59f, 1.59f)
                lineTo(6f, 13f)
                lineTo(2f, 9f)
                lineToRelative(4f, -4f)
                lineToRelative(1.41f, 1.41f)
                lineTo(5.83f, 8f)
                horizontalLineToRelative(4.25f)
                close()
            }
        }.build()
        return _RoundaboutLeft!!
    }

@Suppress("ObjectPropertyName")
private var _RoundaboutLeft: ImageVector? = null
