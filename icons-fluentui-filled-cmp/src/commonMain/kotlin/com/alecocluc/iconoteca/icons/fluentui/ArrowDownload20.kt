package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowDownload20: ImageVector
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
                moveTo(15.24f, 16.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(4.76f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(10.6f)
                close()
                moveTo(10f, 2f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.75f, 0.65f)
                verticalLineTo(12.95f)
                lineToRelative(2.97f, -2.98f)
                curveToRelative(0.27f, -0.26f, 0.68f, -0.29f, 0.98f, -0.07f)
                lineToRelative(0.08f, 0.07f)
                curveToRelative(0.27f, 0.27f, 0.3f, 0.68f, 0.07f, 0.98f)
                lineToRelative(-0.07f, 0.08f)
                lineToRelative(-4.24f, 4.25f)
                lineToRelative(-0.07f, 0.07f)
                lineToRelative(-0.1f, 0.05f)
                lineToRelative(-0.03f, 0.03f)
                lineToRelative(-0.1f, 0.03f)
                lineToRelative(-0.11f, 0.03f)
                lineToRelative(-0.07f, 0.01f)
                horizontalLineTo(10f)
                lineToRelative(-0.15f, -0.01f)
                lineToRelative(-0.08f, -0.03f)
                arcToRelative(0.73f, 0.73f, 0f, false, true, -0.26f, -0.14f)
                lineToRelative(-4.29f, -4.29f)
                arcTo(0.75f, 0.75f, 0f, false, true, 6.2f, 9.9f)
                lineToRelative(0.08f, 0.07f)
                lineToRelative(2.97f, 2.97f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _ArrowDownload20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownload20: ImageVector? = null
