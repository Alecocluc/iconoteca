package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowUpload20: ImageVector
    get() {
        if (_ArrowUpload20 != null) {
            return _ArrowUpload20!!
        }
        _ArrowUpload20 = ImageVector.Builder(
            name = "ArrowUpload20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.09f, -0.99f)
                horizontalLineTo(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.09f, 0.98f)
                lineTo(4f, 3f)
                horizontalLineToRelative(11f)
                close()
                moveTo(9.5f, 18f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.41f)
                verticalLineTo(5.7f)
                lineToRelative(3.64f, 3.65f)
                curveToRelative(0.17f, 0.18f, 0.44f, 0.2f, 0.64f, 0.06f)
                lineToRelative(0.07f, -0.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.06f, -0.63f)
                lineToRelative(-0.06f, -0.07f)
                lineToRelative(-4.5f, -4.5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 9.6f, 4f)
                horizontalLineToRelative(-0.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.19f)
                lineTo(4.64f, 8.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.64f, 0.76f)
                lineToRelative(0.07f, -0.06f)
                lineTo(9f, 5.71f)
                verticalLineTo(17.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                close()
            }
        }.build()
        return _ArrowUpload20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpload20: ImageVector? = null
