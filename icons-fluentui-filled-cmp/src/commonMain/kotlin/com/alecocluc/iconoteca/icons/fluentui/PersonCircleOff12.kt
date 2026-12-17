package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonCircleOff12: ImageVector
    get() {
        if (_PersonCircleOff12 != null) {
            return _PersonCircleOff12!!
        }
        _PersonCircleOff12 = ImageVector.Builder(
            name = "PersonCircleOff12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.15f, 1.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(9f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-0.99f, -0.98f)
                arcToRelative(5f, 5f, 0f, false, true, -7.03f, -7.03f)
                lineToRelative(-0.98f, -0.99f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(4.78f, 6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.56f, 0.26f)
                arcToRelative(0.84f, 0.84f, 0f, false, false, -0.22f, 0.55f)
                verticalLineToRelative(0.16f)
                curveToRelative(0f, 0.82f, 0.82f, 1.53f, 2f, 1.53f)
                curveToRelative(0.56f, 0f, 1.03f, -0.16f, 1.38f, -0.42f)
                lineTo(5.29f, 6f)
                horizontalLineToRelative(-0.51f)
                close()
                moveTo(6f, 1f)
                arcToRelative(5f, 5f, 0f, false, true, 4.43f, 7.31f)
                lineTo(6.76f, 4.64f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -1.4f)
                lineTo(3.69f, 1.56f)
                curveTo(4.38f, 1.2f, 5.17f, 1f, 6f, 1f)
                close()
            }
        }.build()
        return _PersonCircleOff12!!
    }

@Suppress("ObjectPropertyName")
private var _PersonCircleOff12: ImageVector? = null
