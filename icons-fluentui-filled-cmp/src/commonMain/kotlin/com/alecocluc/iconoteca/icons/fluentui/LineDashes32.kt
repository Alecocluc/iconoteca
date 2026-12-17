package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LineDashes32: ImageVector
    get() {
        if (_LineDashes32 != null) {
            return _LineDashes32!!
        }
        _LineDashes32 = ImageVector.Builder(
            name = "LineDashes32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(28.63f, 3.37f)
                curveToRelative(0.5f, 0.48f, 0.5f, 1.28f, 0f, 1.76f)
                lineToRelative(-0.98f, 0.98f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -1.76f, -1.76f)
                lineToRelative(0.98f, -0.98f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                close()
                moveToRelative(-4.9f, 4.9f)
                curveToRelative(0.5f, 0.48f, 0.5f, 1.27f, 0f, 1.76f)
                lineToRelative(-1.95f, 1.96f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -1.77f, -1.77f)
                lineToRelative(1.96f, -1.96f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.77f, 0f)
                close()
                moveToRelative(-5.87f, 5.87f)
                curveToRelative(0.5f, 0.49f, 0.5f, 1.28f, 0f, 1.76f)
                lineToRelative(-1.96f, 1.96f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -1.76f, -1.76f)
                lineToRelative(1.96f, -1.96f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                close()
                moveTo(12f, 20f)
                curveToRelative(0.49f, 0.49f, 0.49f, 1.28f, 0f, 1.77f)
                lineToRelative(-1.96f, 1.96f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.77f, -1.77f)
                lineToRelative(1.96f, -1.96f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.77f, 0f)
                close()
                moveTo(6.1f, 25.9f)
                curveToRelative(0.5f, 0.49f, 0.5f, 1.28f, 0f, 1.76f)
                lineToRelative(-0.98f, 0.98f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, -1.76f)
                lineToRelative(0.98f, -0.98f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                close()
            }
        }.build()
        return _LineDashes32!!
    }

@Suppress("ObjectPropertyName")
private var _LineDashes32: ImageVector? = null
