package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Replay28: ImageVector
    get() {
        if (_Replay28 != null) {
            return _Replay28!!
        }
        _Replay28 = ImageVector.Builder(
            name = "Replay28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 3.5f)
                curveToRelative(-3.34f, 0f, -6.32f, 1.56f, -8.25f, 4f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(1.81f)
                arcToRelative(12f, 12f, 0f, true, true, -2.92f, 6.56f)
                arcToRelative(0.71f, 0.71f, 0f, false, true, 0.71f, -0.62f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, 0.77f, 0.89f)
                arcTo(10.5f, 10.5f, 0f, true, false, 14f, 3.5f)
                close()
                moveToRelative(-0.74f, 5.7f)
                arcTo(1.5f, 1.5f, 0f, false, false, 11f, 10.5f)
                verticalLineToRelative(7f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.26f, 1.29f)
                lineToRelative(6f, -3.5f)
                curveToRelative(0.99f, -0.57f, 0.99f, -2f, 0f, -2.59f)
                lineToRelative(-6f, -3.5f)
                close()
                moveToRelative(-0.76f, 1.3f)
                lineToRelative(6f, 3.5f)
                lineToRelative(-6f, 3.5f)
                verticalLineToRelative(-7f)
                close()
            }
        }.build()
        return _Replay28!!
    }

@Suppress("ObjectPropertyName")
private var _Replay28: ImageVector? = null
