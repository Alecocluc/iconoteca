package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonWrench20: ImageVector
    get() {
        if (_PersonWrench20 != null) {
            return _PersonWrench20!!
        }
        _PersonWrench20 = ImageVector.Builder(
            name = "PersonWrench20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 6f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(5.23f, 5f)
                horizontalLineTo(5f)
                arcTo(2f, 2f, 0f, false, false, 3f, 13f)
                curveToRelative(0f, 1.7f, 0.83f, 2.97f, 2.13f, 3.8f)
                curveToRelative(0.82f, 0.51f, 1.8f, 0.86f, 2.9f, 1.04f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0.7f, -2.12f)
                lineToRelative(2.32f, -2.32f)
                curveToRelative(-0.16f, -0.8f, -0.1f, -1.63f, 0.18f, -2.4f)
                close()
                moveToRelative(4.66f, -1.98f)
                curveToRelative(0.37f, 0.05f, 0.47f, 0.48f, 0.21f, 0.75f)
                lineToRelative(-0.97f, 0.97f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 2.13f, 2.13f)
                lineToRelative(0.97f, -0.97f)
                curveToRelative(0.27f, -0.26f, 0.7f, -0.16f, 0.75f, 0.2f)
                arcToRelative(3.51f, 3.51f, 0f, false, true, -4.68f, 3.73f)
                lineToRelative(-2.73f, 2.73f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -2.13f, -2.13f)
                lineToRelative(2.73f, -2.73f)
                arcToRelative(3.52f, 3.52f, 0f, false, true, 3.72f, -4.68f)
                close()
            }
        }.build()
        return _PersonWrench20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonWrench20: ImageVector? = null
