package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Cloud28: ImageVector
    get() {
        if (_Cloud28 != null) {
            return _Cloud28!!
        }
        _Cloud28 = ImageVector.Builder(
            name = "Cloud28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 6.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -5.5f, 5.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, 0.72f)
                horizontalLineTo(7.5f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(13f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineToRelative(-0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.72f)
                arcTo(5.5f, 5.5f, 0f, false, false, 14f, 6.5f)
                close()
                moveToRelative(-6.93f, 4.52f)
                arcToRelative(7f, 7f, 0f, false, true, 13.86f, 0f)
                arcTo(5.5f, 5.5f, 0f, false, true, 20.5f, 22f)
                horizontalLineToRelative(-13f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -0.43f, -10.98f)
                close()
            }
        }.build()
        return _Cloud28!!
    }

@Suppress("ObjectPropertyName")
private var _Cloud28: ImageVector? = null
