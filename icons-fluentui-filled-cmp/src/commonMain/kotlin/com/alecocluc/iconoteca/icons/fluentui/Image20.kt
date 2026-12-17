package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Image20: ImageVector
    get() {
        if (_Image20 != null) {
            return _Image20!!
        }
        _Image20 = ImageVector.Builder(
            name = "Image20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.65f, 0.2f, 1.25f, 0.56f, 1.74f)
                lineToRelative(5.39f, -5.3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.1f, 0f)
                lineToRelative(5.4f, 5.3f)
                curveToRelative(0.34f, -0.49f, 0.55f, -1.1f, 0.55f, -1.74f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                close()
                moveToRelative(0f, 14f)
                curveToRelative(-0.65f, 0f, -1.24f, -0.2f, -1.73f, -0.55f)
                lineToRelative(5.38f, -5.3f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(5.38f, 5.3f)
                curveToRelative(-0.49f, 0.35f, -1.08f, 0.55f, -1.73f, 0.55f)
                horizontalLineTo(6f)
                close()
                moveToRelative(6.5f, -8.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, 2.5f)
                close()
            }
        }.build()
        return _Image20!!
    }

@Suppress("ObjectPropertyName")
private var _Image20: ImageVector? = null
