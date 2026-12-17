package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TeardropBottomRight48: ImageVector
    get() {
        if (_TeardropBottomRight48 != null) {
            return _TeardropBottomRight48!!
        }
        _TeardropBottomRight48 = ImageVector.Builder(
            name = "TeardropBottomRight48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 24f)
                arcToRelative(20f, 20f, 0f, true, true, 40f, 0f)
                verticalLineToRelative(15.75f)
                curveTo(44f, 42.1f, 42.1f, 44f, 39.75f, 44f)
                horizontalLineTo(24f)
                arcTo(20f, 20f, 0f, false, true, 4f, 24f)
                close()
                moveTo(24f, 6.5f)
                arcToRelative(17.5f, 17.5f, 0f, true, false, 0f, 35f)
                horizontalLineToRelative(15.75f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(24f)
                arcTo(17.5f, 17.5f, 0f, false, false, 24f, 6.5f)
                close()
            }
        }.build()
        return _TeardropBottomRight48!!
    }

@Suppress("ObjectPropertyName")
private var _TeardropBottomRight48: ImageVector? = null
