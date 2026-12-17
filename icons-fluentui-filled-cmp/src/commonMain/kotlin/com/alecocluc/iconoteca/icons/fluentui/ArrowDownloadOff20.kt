package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowDownloadOff20: ImageVector
    get() {
        if (_ArrowDownloadOff20 != null) {
            return _ArrowDownloadOff20!!
        }
        _ArrowDownloadOff20 = ImageVector.Builder(
            name = "ArrowDownloadOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9.25f, 9.96f)
                lineToRelative(-7.1f, -7.1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.71f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-4.6f, -4.59f)
                lineToRelative(-2.01f, 2.02f)
                lineToRelative(-0.07f, 0.06f)
                lineToRelative(-0.1f, 0.06f)
                lineToRelative(-0.03f, 0.02f)
                lineToRelative(-0.1f, 0.04f)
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
                verticalLineTo(9.96f)
                close()
                moveToRelative(2.24f, 2.24f)
                lineToRelative(-0.74f, -0.74f)
                verticalLineToRelative(1.48f)
                lineToRelative(0.74f, -0.74f)
                close()
                moveToRelative(2.48f, -0.35f)
                lineToRelative(-1.06f, -1.06f)
                lineToRelative(0.8f, -0.82f)
                curveToRelative(0.27f, -0.26f, 0.7f, -0.29f, 0.99f, -0.07f)
                lineToRelative(0.08f, 0.07f)
                curveToRelative(0.27f, 0.27f, 0.3f, 0.68f, 0.07f, 0.98f)
                lineToRelative(-0.07f, 0.08f)
                lineToRelative(-0.81f, 0.82f)
                close()
                moveTo(9.25f, 7.13f)
                lineToRelative(1.5f, 1.5f)
                verticalLineTo(2.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0.1f)
                verticalLineToRelative(4.38f)
                close()
                moveToRelative(6f, 9.37f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(10.6f)
                close()
            }
        }.build()
        return _ArrowDownloadOff20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownloadOff20: ImageVector? = null
