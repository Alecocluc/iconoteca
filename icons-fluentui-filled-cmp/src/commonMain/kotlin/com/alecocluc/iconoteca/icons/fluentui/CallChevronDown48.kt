package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CallChevronDown48: ImageVector
    get() {
        if (_CallChevronDown48 != null) {
            return _CallChevronDown48!!
        }
        _CallChevronDown48 = ImageVector.Builder(
            name = "CallChevronDown48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.16f, 3.75f)
                arcToRelative(5.25f, 5.25f, 0f, false, true, 4.96f, 3.52f)
                lineToRelative(1.57f, 4.48f)
                curveToRelative(0.77f, 2.2f, 0f, 4.66f, -1.9f, 6.01f)
                lineToRelative(-2.77f, 1.98f)
                curveToRelative(-0.81f, 0.58f, -1.02f, 1.34f, -0.8f, 1.9f)
                curveToRelative(1.01f, 2.45f, 3.3f, 5.76f, 5.17f, 7.68f)
                curveToRelative(0.45f, 0.46f, 1.22f, 0.62f, 2.07f, 0.31f)
                lineToRelative(2.95f, -1.08f)
                arcToRelative(5.25f, 5.25f, 0f, false, true, 5.86f, 1.58f)
                lineToRelative(2.41f, 2.92f)
                curveToRelative(1.4f, 1.7f, 1.58f, 4.1f, 0.43f, 5.99f)
                curveToRelative(-2.64f, 4.31f, -8.15f, 6.45f, -12.64f, 3.37f)
                arcTo(39.98f, 39.98f, 0f, false, true, 9.42f, 29.38f)
                arcToRelative(35.8f, 35.8f, 0f, false, true, -4.88f, -16.9f)
                curveTo(4.38f, 7.14f, 9.08f, 3.76f, 14f, 3.76f)
                horizontalLineToRelative(0.15f)
                close()
                moveToRelative(27.46f, 6.62f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 1.76f, 1.76f)
                lineToRelative(-7.5f, 7.5f)
                curveToRelative(-0.48f, 0.5f, -1.28f, 0.5f, -1.76f, 0f)
                lineToRelative(-7.5f, -7.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, -1.76f)
                lineTo(35f, 16.98f)
                lineToRelative(6.62f, -6.61f)
                close()
            }
        }.build()
        return _CallChevronDown48!!
    }

@Suppress("ObjectPropertyName")
private var _CallChevronDown48: ImageVector? = null
