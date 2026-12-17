package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PenProhibited32: ImageVector
    get() {
        if (_PenProhibited32 != null) {
            return _PenProhibited32!!
        }
        _PenProhibited32 = ImageVector.Builder(
            name = "PenProhibited32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.65f, 3.43f)
                arcToRelative(4.89f, 4.89f, 0f, true, true, 6.91f, 6.92f)
                lineToRelative(-4.01f, 4.02f)
                arcToRelative(9f, 9f, 0f, false, false, -2.47f, -0.37f)
                lineToRelative(5.07f, -5.07f)
                arcToRelative(2.89f, 2.89f, 0f, false, false, -4.09f, -4.08f)
                lineTo(5.77f, 22.15f)
                curveToRelative(-0.23f, 0.22f, -0.4f, 0.52f, -0.46f, 0.84f)
                lineToRelative(-1f, 4.7f)
                lineToRelative(4.7f, -1f)
                curveToRelative(0.32f, -0.07f, 0.61f, -0.23f, 0.85f, -0.46f)
                lineTo(13f, 23.08f)
                arcToRelative(9f, 9f, 0f, false, false, 0.37f, 2.47f)
                lineToRelative(-2.1f, 2.1f)
                curveToRelative(-0.5f, 0.5f, -1.14f, 0.85f, -1.84f, 1f)
                lineToRelative(-6.22f, 1.33f)
                arcToRelative(1f, 1f, 0f, false, true, -1.19f, -1.19f)
                lineToRelative(1.34f, -6.22f)
                curveToRelative(0.14f, -0.7f, 0.5f, -1.34f, 1f, -1.84f)
                lineToRelative(17.29f, -17.3f)
                close()
                moveTo(22f, 30.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 0f, -15f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 0f, 15f)
                close()
                moveToRelative(0f, -2f)
                arcToRelative(5.47f, 5.47f, 0f, false, true, -3.12f, -0.97f)
                lineToRelative(7.65f, -7.65f)
                arcTo(5.5f, 5.5f, 0f, false, true, 22f, 28.5f)
                close()
                moveToRelative(3.12f, -10.03f)
                lineToRelative(-7.65f, 7.65f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 7.65f, -7.65f)
                close()
            }
        }.build()
        return _PenProhibited32!!
    }

@Suppress("ObjectPropertyName")
private var _PenProhibited32: ImageVector? = null
