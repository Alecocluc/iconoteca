package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Pen32: ImageVector
    get() {
        if (_Pen32 != null) {
            return _Pen32!!
        }
        _Pen32 = ImageVector.Builder(
            name = "Pen32",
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
                lineToRelative(14.98f, -14.98f)
                lineToRelative(0.28f, 0.28f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.12f)
                lineToRelative(-2.24f, 2.23f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.42f)
                lineToRelative(2.23f, -2.24f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -4.95f)
                lineToRelative(-0.28f, -0.27f)
                lineToRelative(0.9f, -0.9f)
                curveToRelative(1.91f, -1.91f, 1.91f, -5f, 0f, -6.92f)
                close()
                moveToRelative(-5.5f, 1.42f)
                arcToRelative(2.89f, 2.89f, 0f, false, true, 4.09f, 4.08f)
                lineToRelative(-17.3f, 17.3f)
                curveToRelative(-0.23f, 0.23f, -0.52f, 0.39f, -0.84f, 0.46f)
                lineToRelative(-4.7f, 1f)
                lineToRelative(1f, -4.7f)
                curveToRelative(0.07f, -0.32f, 0.23f, -0.62f, 0.46f, -0.85f)
                lineToRelative(17.3f, -17.3f)
                close()
            }
        }.build()
        return _Pen32!!
    }

@Suppress("ObjectPropertyName")
private var _Pen32: ImageVector? = null
