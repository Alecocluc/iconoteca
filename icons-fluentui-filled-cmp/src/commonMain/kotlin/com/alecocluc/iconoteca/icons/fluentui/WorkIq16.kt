package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WorkIq16: ImageVector
    get() {
        if (_WorkIq16 != null) {
            return _WorkIq16!!
        }
        _WorkIq16 = ImageVector.Builder(
            name = "WorkIq16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 2f)
                arcToRelative(7f, 7f, 0f, false, true, 7f, 7f)
                arcToRelative(4f, 4f, 0f, false, true, -3f, 3.87f)
                verticalLineTo(9.5f)
                arcTo(2.5f, 2.5f, 0f, true, false, 9.5f, 12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                arcTo(1.5f, 1.5f, 0f, true, true, 11f, 9.5f)
                verticalLineTo(13f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(13f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                horizontalLineToRelative(-0.5f)
                curveToRelative(-0.95f, 0f, -1.82f, -0.38f, -2.45f, -1f)
                horizontalLineTo(4f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                arcToRelative(7f, 7f, 0f, false, true, 7f, -7f)
                close()
            }
        }.build()
        return _WorkIq16!!
    }

@Suppress("ObjectPropertyName")
private var _WorkIq16: ImageVector? = null
