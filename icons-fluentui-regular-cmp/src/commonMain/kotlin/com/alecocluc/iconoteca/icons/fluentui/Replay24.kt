package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Replay24: ImageVector
    get() {
        if (_Replay24 != null) {
            return _Replay24!!
        }
        _Replay24 = ImageVector.Builder(
            name = "Replay24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 3.5f)
                arcToRelative(8.48f, 8.48f, 0f, false, false, -6.48f, 3f)
                horizontalLineToRelative(1.73f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 3f, 7.25f)
                verticalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(1.64f)
                arcToRelative(10f, 10f, 0f, true, true, -2.4f, 5.2f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, 0.7f, -0.59f)
                curveToRelative(0.48f, 0f, 0.83f, 0.45f, 0.77f, 0.92f)
                arcTo(8.5f, 8.5f, 0f, true, false, 12f, 3.5f)
                close()
                moveToRelative(-0.77f, 4.69f)
                arcTo(1.5f, 1.5f, 0f, false, false, 9f, 9.5f)
                verticalLineToRelative(5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.23f, 1.31f)
                lineToRelative(4.5f, -2.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.62f)
                lineToRelative(-4.5f, -2.5f)
                close()
                moveTo(10.5f, 9.5f)
                lineTo(15f, 12f)
                lineToRelative(-4.5f, 2.5f)
                verticalLineToRelative(-5f)
                close()
            }
        }.build()
        return _Replay24!!
    }

@Suppress("ObjectPropertyName")
private var _Replay24: ImageVector? = null
