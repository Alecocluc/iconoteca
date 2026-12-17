package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EditProhibited32: ImageVector
    get() {
        if (_EditProhibited32 != null) {
            return _EditProhibited32!!
        }
        _EditProhibited32 = ImageVector.Builder(
            name = "EditProhibited32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(28.56f, 3.43f)
                curveToRelative(-1.9f, -1.9f, -5f, -1.9f, -6.91f, 0f)
                lineToRelative(-17.3f, 17.3f)
                arcToRelative(3.7f, 3.7f, 0f, false, false, -1f, 1.84f)
                lineToRelative(-1.33f, 6.22f)
                arcToRelative(1f, 1f, 0f, false, false, 1.19f, 1.19f)
                lineToRelative(6.22f, -1.34f)
                arcToRelative(3.7f, 3.7f, 0f, false, false, 1.84f, -1f)
                lineToRelative(2.1f, -2.1f)
                arcToRelative(9f, 9f, 0f, false, true, -0.37f, -2.46f)
                lineToRelative(-3.14f, 3.15f)
                curveToRelative(-0.24f, 0.23f, -0.53f, 0.39f, -0.85f, 0.46f)
                lineToRelative(-4.7f, 1f)
                lineToRelative(1f, -4.7f)
                curveToRelative(0.07f, -0.32f, 0.23f, -0.62f, 0.46f, -0.85f)
                lineTo(20.75f, 7.16f)
                lineToRelative(4.09f, 4.09f)
                lineTo(22.08f, 14f)
                arcToRelative(9f, 9f, 0f, false, true, 2.47f, 0.37f)
                lineToRelative(4.01f, -4.02f)
                curveToRelative(1.91f, -1.91f, 1.91f, -5f, 0f, -6.92f)
                close()
                moveToRelative(-5.5f, 1.42f)
                arcToRelative(2.89f, 2.89f, 0f, false, true, 4.09f, 4.08f)
                lineToRelative(-0.9f, 0.9f)
                lineToRelative(-4.09f, -4.08f)
                lineToRelative(0.9f, -0.9f)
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
        return _EditProhibited32!!
    }

@Suppress("ObjectPropertyName")
private var _EditProhibited32: ImageVector? = null
