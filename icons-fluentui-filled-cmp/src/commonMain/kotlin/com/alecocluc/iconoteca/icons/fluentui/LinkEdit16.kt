package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LinkEdit16: ImageVector
    get() {
        if (_LinkEdit16 != null) {
            return _LinkEdit16!!
        }
        _LinkEdit16 = ImageVector.Builder(
            name = "LinkEdit16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.26f, 3f)
                horizontalLineToRelative(-0.61f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(0.67f)
                curveToRelative(0.67f, 0.05f, 1.26f, 0.4f, 1.63f, 0.9f)
                curveToRelative(0.46f, -0.3f, 1f, -0.43f, 1.52f, -0.4f)
                arcToRelative(3.73f, 3.73f, 0f, false, false, -3.3f, -2f)
                close()
                moveToRelative(0.67f, 3.44f)
                lineTo(9.88f, 7.5f)
                horizontalLineTo(5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(4.6f)
                curveToRelative(0.3f, 0f, 0.57f, 0.18f, 0.68f, 0.44f)
                close()
                moveToRelative(2.26f, -0.42f)
                arcToRelative(1.58f, 1.58f, 0f, false, false, -0.86f, 0.44f)
                lineTo(9f, 9.78f)
                lineToRelative(-0.95f, 0.95f)
                curveToRelative(-0.36f, 0.36f, -0.61f, 0.8f, -0.73f, 1.3f)
                lineToRelative(-0.3f, 1.2f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, 0.73f, 0.74f)
                lineToRelative(1.22f, -0.3f)
                curveToRelative(0.48f, -0.12f, 0.93f, -0.38f, 1.29f, -0.73f)
                lineToRelative(4.28f, -4.29f)
                arcToRelative(1.56f, 1.56f, 0f, false, false, -1.35f, -2.64f)
                close()
                moveTo(6.25f, 3f)
                horizontalLineToRelative(-0.7f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 0.2f, 7.5f)
                horizontalLineToRelative(0.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, -1.5f)
                horizontalLineTo(5.6f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0.15f, -4.5f)
                horizontalLineToRelative(0.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, -1.5f)
                close()
            }
        }.build()
        return _LinkEdit16!!
    }

@Suppress("ObjectPropertyName")
private var _LinkEdit16: ImageVector? = null
