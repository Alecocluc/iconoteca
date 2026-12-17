package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SquareFoot: ImageVector
    get() {
        if (_SquareFoot != null) {
            return _SquareFoot!!
        }
        _SquareFoot = ImageVector.Builder(
            name = "SquareFoot",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(17.66f, 17.66f)
                lineToRelative(-0.71f, 0.71f)
                curveToRelative(-0.2f, 0.2f, -0.51f, 0.2f, -0.71f, 0f)
                curveToRelative(-0.2f, -0.2f, -0.2f, -0.51f, 0f, -0.71f)
                lineToRelative(0.71f, -0.71f)
                lineToRelative(-1.94f, -1.94f)
                lineToRelative(-0.71f, 0.71f)
                curveToRelative(-0.2f, 0.2f, -0.51f, 0.2f, -0.71f, 0f)
                curveToRelative(-0.2f, -0.2f, -0.2f, -0.51f, 0f, -0.71f)
                lineToRelative(0.71f, -0.71f)
                lineToRelative(-1.94f, -1.94f)
                lineToRelative(-0.71f, 0.71f)
                curveToRelative(-0.2f, 0.2f, -0.51f, 0.2f, -0.71f, 0f)
                curveToRelative(-0.2f, -0.2f, -0.2f, -0.51f, 0f, -0.71f)
                lineToRelative(0.71f, -0.71f)
                lineTo(9.7f, 9.7f)
                lineToRelative(-0.71f, 0.71f)
                curveToRelative(-0.2f, 0.2f, -0.51f, 0.2f, -0.71f, 0f)
                curveToRelative(-0.2f, -0.2f, -0.2f, -0.51f, 0f, -0.71f)
                lineToRelative(0.71f, -0.71f)
                lineToRelative(-1.94f, -1.94f)
                lineToRelative(-0.71f, 0.71f)
                curveToRelative(-0.2f, 0.2f, -0.51f, 0.2f, -0.71f, 0f)
                curveToRelative(-0.2f, -0.2f, -0.2f, -0.51f, 0f, -0.71f)
                lineToRelative(0.71f, -0.71f)
                lineToRelative(-1.49f, -1.49f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.85f, 0.36f)
                verticalLineTo(18f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(12.79f)
                curveToRelative(0.45f, 0f, 0.67f, -0.54f, 0.35f, -0.85f)
                lineToRelative(-1.48f, -1.49f)
                close()
                moveTo(7f, 16f)
                verticalLineToRelative(-4.76f)
                lineTo(12.76f, 17f)
                horizontalLineTo(8f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                close()
            }
        }.build()
        return _SquareFoot!!
    }

@Suppress("ObjectPropertyName")
private var _SquareFoot: ImageVector? = null
