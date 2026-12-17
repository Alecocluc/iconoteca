package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Branch16: ImageVector
    get() {
        if (_Branch16 != null) {
            return _Branch16!!
        }
        _Branch16 = ImageVector.Builder(
            name = "Branch16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.75f, 7.43f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -4.7f, 0.56f)
                curveToRelative(-1.89f, -0.13f, -3.6f, -1.03f, -3.98f, -2.06f)
                arcTo(2.5f, 2.5f, 0f, true, false, 4f, 5.95f)
                verticalLineToRelative(4.1f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 1f, 0f)
                verticalLineTo(7.47f)
                arcToRelative(6.99f, 6.99f, 0f, false, false, 4.05f, 1.52f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 4.93f, -0.18f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -0.22f, -1.38f)
                close()
            }
        }.build()
        return _Branch16!!
    }

@Suppress("ObjectPropertyName")
private var _Branch16: ImageVector? = null
