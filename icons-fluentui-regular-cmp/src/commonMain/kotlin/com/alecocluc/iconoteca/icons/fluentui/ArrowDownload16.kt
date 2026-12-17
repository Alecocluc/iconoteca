package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowDownload16: ImageVector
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
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.09f, 1f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.09f, -1f)
                horizontalLineToRelative(9.09f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(7.91f, 1f)
                horizontalLineTo(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0.41f)
                verticalLineToRelative(8.89f)
                lineToRelative(2.68f, -2.69f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.64f, -0.06f)
                lineToRelative(0.07f, 0.06f)
                curveToRelative(0.17f, 0.17f, 0.2f, 0.44f, 0.06f, 0.64f)
                lineToRelative(-0.06f, 0.07f)
                lineToRelative(-3.54f, 3.53f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.63f, 0.06f)
                lineToRelative(-0.07f, -0.06f)
                lineTo(4.1f, 8.32f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.64f, -0.77f)
                lineToRelative(0.07f, 0.06f)
                lineTo(7.5f, 10.3f)
                verticalLineTo(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.41f, -0.5f)
                horizontalLineTo(8f)
                horizontalLineToRelative(-0.09f)
                close()
            }
        }.build()
        return _ArrowDownload16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownload16: ImageVector? = null
