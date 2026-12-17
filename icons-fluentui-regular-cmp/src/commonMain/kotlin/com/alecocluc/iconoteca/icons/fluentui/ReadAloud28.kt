package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ReadAloud28: ImageVector
    get() {
        if (_ReadAloud28 != null) {
            return _ReadAloud28!!
        }
        _ReadAloud28 = ImageVector.Builder(
            name = "ReadAloud28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.57f, 2.93f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1f, -0.36f)
                arcToRelative(12.64f, 12.64f, 0f, false, true, 6.93f, 12.21f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, -0.06f)
                curveToRelative(0.27f, -6.41f, -3.85f, -9.76f, -6.07f, -10.79f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.36f, -1f)
                close()
                moveToRelative(-6.12f, 1.55f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.4f, 0f)
                lineToRelative(-7f, 18.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.4f, 0.54f)
                lineTo(6.54f, 18f)
                horizontalLineToRelative(8.42f)
                lineToRelative(2.09f, 5.52f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.4f, -0.54f)
                lineToRelative(-7f, -18.5f)
                close()
                moveTo(14.4f, 16.5f)
                horizontalLineTo(7.11f)
                lineToRelative(3.64f, -9.63f)
                lineToRelative(3.64f, 9.63f)
                close()
                moveToRelative(3.8f, -9.86f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -0.88f, 1.22f)
                curveToRelative(1.68f, 1.2f, 3.19f, 2.68f, 3.19f, 5.39f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.5f, 0f)
                curveToRelative(0f, -3.44f, -2f, -5.31f, -3.81f, -6.61f)
                close()
            }
        }.build()
        return _ReadAloud28!!
    }

@Suppress("ObjectPropertyName")
private var _ReadAloud28: ImageVector? = null
