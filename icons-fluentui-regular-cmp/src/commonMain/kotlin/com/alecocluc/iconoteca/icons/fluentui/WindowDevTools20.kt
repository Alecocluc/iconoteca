package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WindowDevTools20: ImageVector
    get() {
        if (_WindowDevTools20 != null) {
            return _WindowDevTools20!!
        }
        _WindowDevTools20 = ImageVector.Builder(
            name = "WindowDevTools20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(2.03f)
                arcToRelative(4.54f, 4.54f, 0f, false, false, -1f, 0f)
                verticalLineTo(7f)
                horizontalLineTo(4f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(3.5f)
                curveToRelative(-0.23f, 0.3f, -0.38f, 0.65f, -0.45f, 1f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(6f)
                close()
                moveToRelative(10.04f, 3.59f)
                lineTo(11.6f, 8.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.57f, 1.58f)
                curveToRelative(0.16f, -0.3f, 0.35f, -0.58f, 0.57f, -0.84f)
                close()
                moveTo(6f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                horizontalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(3.1f, 4.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(6.96f, 11f)
                lineTo(9.1f, 8.85f)
                close()
                moveToRelative(7.8f, 0.17f)
                curveToRelative(0.36f, 0.05f, 0.46f, 0.48f, 0.2f, 0.75f)
                lineToRelative(-0.97f, 0.97f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 2.13f, 2.13f)
                lineToRelative(0.97f, -0.97f)
                curveToRelative(0.27f, -0.26f, 0.7f, -0.16f, 0.75f, 0.2f)
                arcToRelative(3.51f, 3.51f, 0f, false, true, -4.68f, 3.73f)
                lineToRelative(-2.73f, 2.73f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -2.13f, -2.13f)
                lineToRelative(2.73f, -2.73f)
                arcToRelative(3.52f, 3.52f, 0f, false, true, 3.72f, -4.68f)
                close()
            }
        }.build()
        return _WindowDevTools20!!
    }

@Suppress("ObjectPropertyName")
private var _WindowDevTools20: ImageVector? = null
