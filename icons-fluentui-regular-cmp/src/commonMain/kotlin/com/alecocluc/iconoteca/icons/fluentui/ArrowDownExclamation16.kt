package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowDownExclamation16: ImageVector
    get() {
        if (_ArrowDownExclamation16 != null) {
            return _ArrowDownExclamation16!!
        }
        _ArrowDownExclamation16 = ImageVector.Builder(
            name = "ArrowDownExclamation16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 3.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                curveToRelative(0f, 2.16f, -0.63f, 4.5f, -0.99f, 5.64f)
                arcToRelative(0.52f, 0.52f, 0f, false, true, -0.51f, 0.36f)
                arcToRelative(0.52f, 0.52f, 0f, false, true, -0.51f, -0.36f)
                arcTo(20.46f, 20.46f, 0f, false, true, 3f, 3.5f)
                close()
                moveTo(4.5f, 1f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 3.5f)
                curveToRelative(0f, 2.32f, 0.67f, 4.77f, 1.04f, 5.94f)
                curveToRelative(0.2f, 0.65f, 0.8f, 1.06f, 1.46f, 1.06f)
                curveToRelative(0.66f, 0f, 1.26f, -0.41f, 1.46f, -1.06f)
                arcTo(21.43f, 21.43f, 0f, false, false, 7f, 3.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 1f)
                close()
                moveToRelative(7f, 0f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(11.8f)
                lineToRelative(1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineTo(11f, 13.29f)
                verticalLineTo(1.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(-7f, 11.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveToRelative(-1.75f, 0.75f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 3.5f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -3.5f, 0f)
                close()
            }
        }.build()
        return _ArrowDownExclamation16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownExclamation16: ImageVector? = null
