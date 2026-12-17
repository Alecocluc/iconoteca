package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowDownExclamation16: ImageVector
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
                moveTo(4.5f, 1f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 3.5f)
                curveToRelative(0f, 2.32f, 0.67f, 4.77f, 1.04f, 5.94f)
                curveToRelative(0.2f, 0.65f, 0.8f, 1.06f, 1.46f, 1.06f)
                curveToRelative(0.66f, 0f, 1.26f, -0.41f, 1.46f, -1.06f)
                arcTo(21.43f, 21.43f, 0f, false, false, 7f, 3.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 1f)
                close()
                moveTo(2.75f, 13.25f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 3.5f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -3.5f, 0f)
                close()
                moveTo(12f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(11.8f)
                lineToRelative(-1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(12f, 13.29f)
                verticalLineTo(1.5f)
                close()
            }
        }.build()
        return _ArrowDownExclamation16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownExclamation16: ImageVector? = null
