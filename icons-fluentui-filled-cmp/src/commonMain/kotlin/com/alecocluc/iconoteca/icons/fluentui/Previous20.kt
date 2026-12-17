package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Previous20: ImageVector
    get() {
        if (_Previous20 != null) {
            return _Previous20!!
        }
        _Previous20 = ImageVector.Builder(
            name = "Previous20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 4.25f)
                curveToRelative(0f, -1f, -1.12f, -1.6f, -1.95f, -1.04f)
                lineToRelative(-8.5f, 5.71f)
                curveToRelative(-0.73f, 0.5f, -0.73f, 1.57f, 0f, 2.07f)
                lineToRelative(8.5f, 5.8f)
                curveToRelative(0.83f, 0.56f, 1.95f, -0.03f, 1.95f, -1.04f)
                verticalLineTo(4.25f)
                close()
                moveTo(3f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-13f)
                close()
            }
        }.build()
        return _Previous20!!
    }

@Suppress("ObjectPropertyName")
private var _Previous20: ImageVector? = null
