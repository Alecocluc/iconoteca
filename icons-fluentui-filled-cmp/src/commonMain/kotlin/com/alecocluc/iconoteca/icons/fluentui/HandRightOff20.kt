package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HandRightOff20: ImageVector
    get() {
        if (_HandRightOff20 != null) {
            return _HandRightOff20!!
        }
        _HandRightOff20 = ImageVector.Builder(
            name = "HandRightOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 5.25f)
                curveToRelative(0f, -0.15f, 0.05f, -0.3f, 0.13f, -0.42f)
                lineTo(2.15f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-3.72f, -3.71f)
                curveToRelative(-0.25f, 0.31f, -0.49f, 0.64f, -0.7f, 0.98f)
                curveToRelative(-0.37f, 0.6f, -0.71f, 1.23f, -1.05f, 1.86f)
                curveToRelative(-0.36f, 0.68f, -0.59f, 1.02f, -1.68f, 1.02f)
                horizontalLineTo(6.95f)
                curveTo(6f, 18f, 5.64f, 17.47f, 5f, 16f)
                arcToRelative(11.7f, 11.7f, 0f, false, true, -1f, -3.5f)
                verticalLineTo(5.25f)
                close()
                moveToRelative(2.5f, 1.96f)
                lineToRelative(-1f, -1f)
                verticalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(7.2f)
                close()
                moveTo(8f, 3.75f)
                verticalLineToRelative(2.13f)
                lineToRelative(-1.5f, -1.5f)
                verticalLineToRelative(-0.63f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveToRelative(3.1f, 5.24f)
                lineToRelative(3.71f, 3.7f)
                curveToRelative(0.22f, -0.2f, 0.45f, -0.39f, 0.69f, -0.56f)
                lineToRelative(1.3f, -0.99f)
                curveToRelative(0.13f, -0.09f, 0.2f, -0.23f, 0.2f, -0.38f)
                curveToRelative(0f, -0.05f, 0f, -0.1f, -0.02f, -0.14f)
                curveToRelative(-0.2f, -0.8f, -1f, -1.12f, -1.98f, -1.12f)
                curveToRelative(-0.6f, 0f, -1.34f, 0.32f, -2f, 0.75f)
                verticalLineToRelative(-6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.4f, 0.49f)
                close()
                moveTo(9f, 6.88f)
                lineToRelative(1.5f, 1.5f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(4.13f)
                close()
            }
        }.build()
        return _HandRightOff20!!
    }

@Suppress("ObjectPropertyName")
private var _HandRightOff20: ImageVector? = null
