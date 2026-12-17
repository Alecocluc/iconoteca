package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonCircleOff12: ImageVector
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
                moveToRelative(1.7f, 2.4f)
                arcToRelative(4f, 4f, 0f, false, false, 5.6f, 5.6f)
                lineTo(7.38f, 8.09f)
                curveToRelative(-0.35f, 0.26f, -0.82f, 0.42f, -1.38f, 0.42f)
                curveToRelative(-1.18f, 0f, -2f, -0.71f, -2f, -1.53f)
                verticalLineToRelative(-0.16f)
                curveToRelative(0f, -0.2f, 0.09f, -0.4f, 0.22f, -0.55f)
                arcTo(0.75f, 0.75f, 0f, false, true, 4.78f, 6f)
                horizontalLineToRelative(0.51f)
                lineTo(2.84f, 3.55f)
                close()
                moveTo(6f, 1f)
                arcToRelative(5f, 5f, 0f, false, true, 4.43f, 7.31f)
                lineToRelative(-0.75f, -0.75f)
                arcTo(3.99f, 3.99f, 0f, false, false, 6f, 2f)
                curveToRelative(-0.55f, 0f, -1.08f, 0.11f, -1.56f, 0.32f)
                lineToRelative(-0.75f, -0.75f)
                curveTo(4.38f, 1.2f, 5.17f, 1f, 6f, 1f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0.76f, 1.64f)
                lineToRelative(-1.4f, -1.4f)
                arcTo(1f, 1f, 0f, false, true, 6f, 3f)
                close()
            }
        }.build()
        return _PersonCircleOff12!!
    }

@Suppress("ObjectPropertyName")
private var _PersonCircleOff12: ImageVector? = null
