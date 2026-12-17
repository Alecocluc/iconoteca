package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowDownload16: ImageVector
    get() {
        if (_ArrowDownload16 != null) {
            return _ArrowDownload16!!
        }
        _ArrowDownload16 = ImageVector.Builder(
            name = "ArrowDownload16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 13f)
                horizontalLineToRelative(9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(9.1f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(7.9f, 1f)
                horizontalLineTo(8f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                lineToRelative(0.01f, 0.1f)
                verticalLineToRelative(7.69f)
                lineToRelative(2.26f, -2.26f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.97f, -0.07f)
                lineToRelative(0.09f, 0.07f)
                curveToRelative(0.26f, 0.27f, 0.29f, 0.69f, 0.07f, 0.98f)
                lineToRelative(-0.07f, 0.08f)
                lineToRelative(-3.54f, 3.54f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.98f, 0.07f)
                lineToRelative(-0.08f, -0.07f)
                lineToRelative(-3.54f, -3.54f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, -1.13f)
                lineToRelative(0.08f, 0.07f)
                lineToRelative(2.26f, 2.26f)
                verticalLineTo(1.75f)
                curveToRelative(0f, -0.38f, 0.28f, -0.7f, 0.65f, -0.74f)
                lineTo(8f, 1f)
                horizontalLineToRelative(-0.1f)
                close()
            }
        }.build()
        return _ArrowDownload16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownload16: ImageVector? = null
