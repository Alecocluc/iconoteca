package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowDownload20: ImageVector
    get() {
        if (_ArrowDownload20 != null) {
            return _ArrowDownload20!!
        }
        _ArrowDownload20 = ImageVector.Builder(
            name = "ArrowDownload20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 17f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.09f, 1f)
                horizontalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.09f, -1f)
                horizontalLineTo(15.5f)
                close()
                moveTo(10f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0.41f)
                verticalLineTo(14.3f)
                lineToRelative(3.64f, -3.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.64f, -0.06f)
                lineToRelative(0.07f, 0.06f)
                curveToRelative(0.17f, 0.17f, 0.2f, 0.44f, 0.06f, 0.63f)
                lineToRelative(-0.06f, 0.07f)
                lineToRelative(-4.5f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.25f, 0.14f)
                lineTo(10f, 16f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.4f, -0.2f)
                lineToRelative(-4.46f, -4.45f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.64f, -0.76f)
                lineToRelative(0.07f, 0.06f)
                lineToRelative(3.65f, 3.64f)
                verticalLineTo(2.5f)
                curveToRelative(0f, -0.27f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _ArrowDownload20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownload20: ImageVector? = null
