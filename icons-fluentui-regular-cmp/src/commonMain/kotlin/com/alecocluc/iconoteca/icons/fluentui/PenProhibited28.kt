package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PenProhibited28: ImageVector
    get() {
        if (_PenProhibited28 != null) {
            return _PenProhibited28!!
        }
        _PenProhibited28 = ImageVector.Builder(
            name = "PenProhibited28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.29f, 3.15f)
                arcToRelative(3.93f, 3.93f, 0f, true, true, 5.56f, 5.56f)
                lineToRelative(-4.36f, 4.36f)
                arcToRelative(7.57f, 7.57f, 0f, false, false, -2.14f, 0.02f)
                lineToRelative(5.44f, -5.44f)
                arcToRelative(2.43f, 2.43f, 0f, false, false, -3.44f, -3.44f)
                lineTo(5.56f, 19f)
                curveToRelative(-0.26f, 0.26f, -0.44f, 0.58f, -0.54f, 0.93f)
                lineToRelative(-1.19f, 4.24f)
                lineToRelative(4.24f, -1.19f)
                curveToRelative(0.35f, -0.1f, 0.67f, -0.28f, 0.93f, -0.54f)
                lineToRelative(3.09f, -3.09f)
                arcToRelative(7.56f, 7.56f, 0f, false, false, -0.02f, 2.15f)
                lineToRelative(-2f, 2f)
                curveToRelative(-0.45f, 0.44f, -1f, 0.76f, -1.6f, 0.93f)
                lineToRelative(-5.52f, 1.54f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.92f, -0.92f)
                lineToRelative(1.54f, -5.53f)
                curveToRelative(0.17f, -0.6f, 0.5f, -1.14f, 0.93f, -1.58f)
                lineTo(19.3f, 3.15f)
                close()
                moveTo(19.5f, 27f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, 0f, -13f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 0f, 13f)
                close()
                moveToRelative(0f, -1.5f)
                arcToRelative(4.98f, 4.98f, 0f, false, true, -2.97f, -0.97f)
                lineToRelative(7f, -7f)
                arcToRelative(5f, 5f, 0f, false, true, -4.03f, 7.97f)
                close()
                moveToRelative(2.97f, -9.03f)
                lineToRelative(-7f, 7f)
                arcToRelative(5f, 5f, 0f, false, true, 7f, -7f)
                close()
            }
        }.build()
        return _PenProhibited28!!
    }

@Suppress("ObjectPropertyName")
private var _PenProhibited28: ImageVector? = null
