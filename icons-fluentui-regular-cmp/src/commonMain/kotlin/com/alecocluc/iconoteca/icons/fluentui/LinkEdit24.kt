package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LinkEdit24: ImageVector
    get() {
        if (_LinkEdit24 != null) {
            return _LinkEdit24!!
        }
        _LinkEdit24 = ImageVector.Builder(
            name = "LinkEdit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 5.75f)
                arcTo(0.75f, 0.75f, 0f, false, false, 9.25f, 5f)
                horizontalLineToRelative(-2.5f)
                arcTo(5f, 5f, 0f, false, false, 7f, 15f)
                horizontalLineToRelative(2.36f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.11f, -1.5f)
                horizontalLineTo(6.8f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 0.2f, -7f)
                horizontalLineToRelative(2.36f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.64f, -0.75f)
                close()
                moveTo(22f, 10f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, -5f)
                horizontalLineToRelative(-2.36f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(2.46f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.3f, 3.6f)
                curveToRelative(0.51f, 0.12f, 1f, 0.37f, 1.43f, 0.75f)
                curveToRelative(0.04f, -0.27f, 0.07f, -0.56f, 0.07f, -0.85f)
                close()
                moveToRelative(-5f, -0.75f)
                horizontalLineTo(6.9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(10.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, -1.5f)
                close()
                moveToRelative(1.1f, 2.42f)
                lineToRelative(-5.9f, 5.9f)
                curveToRelative(-0.35f, 0.34f, -0.6f, 0.78f, -0.71f, 1.25f)
                lineToRelative(-0.46f, 1.83f)
                curveToRelative(-0.2f, 0.8f, 0.52f, 1.52f, 1.32f, 1.32f)
                lineToRelative(1.83f, -0.46f)
                curveToRelative(0.47f, -0.12f, 0.9f, -0.36f, 1.25f, -0.7f)
                lineToRelative(5.9f, -5.9f)
                arcToRelative(2.29f, 2.29f, 0f, false, false, -3.23f, -3.24f)
                close()
            }
        }.build()
        return _LinkEdit24!!
    }

@Suppress("ObjectPropertyName")
private var _LinkEdit24: ImageVector? = null
