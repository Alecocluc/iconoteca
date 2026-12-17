package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.OpenOff28: ImageVector
    get() {
        if (_OpenOff28 != null) {
            return _OpenOff28!!
        }
        _OpenOff28 = ImageVector.Builder(
            name = "OpenOff28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(3.28f, 2.22f)
                lineToRelative(22.5f, 22.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineToRelative(-1.47f, -1.47f)
                curveToRelative(-0.64f, 0.44f, -1.42f, 0.69f, -2.25f, 0.69f)
                horizontalLineTo(7f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(7f)
                curveToRelative(0f, -0.83f, 0.25f, -1.6f, 0.7f, -2.25f)
                lineTo(2.21f, 3.28f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                close()
                moveToRelative(18.5f, 20.62f)
                lineTo(5.16f, 6.22f)
                arcTo(2f, 2f, 0f, false, false, 5f, 7f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(14f)
                arcToRelative(2f, 2f, 0f, false, false, 0.78f, -0.16f)
                close()
                moveTo(6.25f, 3.07f)
                lineTo(8.18f, 5f)
                horizontalLineToRelative(3.32f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(7f)
                curveToRelative(-0.26f, 0f, -0.5f, 0.02f, -0.75f, 0.07f)
                close()
                moveToRelative(18.68f, 18.68f)
                lineTo(23f, 19.82f)
                verticalLineTo(16.5f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineTo(21f)
                curveToRelative(0f, 0.26f, -0.02f, 0.5f, -0.07f, 0.75f)
                close()
                moveTo(15.5f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineTo(24f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(7.5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(6.41f)
                lineToRelative(-5.8f, 5.8f)
                arcToRelative(1f, 1f, 0f, true, true, -1.4f, -1.42f)
                lineTo(21.58f, 5f)
                horizontalLineTo(16.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
        }.build()
        return _OpenOff28!!
    }

@Suppress("ObjectPropertyName")
private var _OpenOff28: ImageVector? = null
