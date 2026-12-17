package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Megaphone12: ImageVector
    get() {
        if (_Megaphone12 != null) {
            return _Megaphone12!!
        }
        _Megaphone12 = ImageVector.Builder(
            name = "Megaphone12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.96f, 1.1f)
                arcTo(1.5f, 1.5f, 0f, false, true, 11f, 2.5f)
                verticalLineToRelative(6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.96f, 1.43f)
                lineToRelative(-2.06f, -0.66f)
                arcTo(2f, 2f, 0f, false, true, 3f, 9f)
                verticalLineTo(8f)
                lineToRelative(-0.96f, -0.3f)
                arcTo(1.5f, 1.5f, 0f, false, true, 1f, 6.27f)
                verticalLineTo(5.19f)
                curveToRelative(0f, -0.62f, 0.38f, -1.18f, 0.96f, -1.4f)
                lineToRelative(7f, -2.69f)
                close()
                moveTo(4f, 8.32f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                verticalLineToRelative(-0.04f)
                lineToRelative(-2f, -0.64f)
                close()
            }
        }.build()
        return _Megaphone12!!
    }

@Suppress("ObjectPropertyName")
private var _Megaphone12: ImageVector? = null
