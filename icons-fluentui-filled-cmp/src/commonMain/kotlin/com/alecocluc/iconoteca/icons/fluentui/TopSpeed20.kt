package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TopSpeed20: ImageVector
    get() {
        if (_TopSpeed20 != null) {
            return _TopSpeed20!!
        }
        _TopSpeed20 = ImageVector.Builder(
            name = "TopSpeed20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, false, true, 5.52f, 13.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.04f, -1.1f)
                arcToRelative(6.48f, 6.48f, 0f, false, false, 1.94f, -3.7f)
                horizontalLineToRelative(-1.17f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(1.23f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -5.73f, -5.96f)
                verticalLineToRelative(1.27f)
                curveToRelative(0f, 0.4f, -0.36f, 0.69f, -0.75f, 0.69f)
                curveToRelative(-0.4f, 0f, -0.75f, -0.3f, -0.75f, -0.69f)
                verticalLineTo(3.54f)
                arcTo(6.47f, 6.47f, 0f, false, false, 5.97f, 4.9f)
                lineToRelative(0.8f, 0.82f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.05f, 1.06f)
                lineToRelative(-0.81f, -0.82f)
                arcTo(6.47f, 6.47f, 0f, false, false, 3.52f, 9.5f)
                horizontalLineToRelative(1.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(3.58f)
                curveToRelative(0.2f, 1.34f, 0.82f, 2.54f, 1.71f, 3.48f)
                lineToRelative(0.23f, 0.23f)
                lineToRelative(0.05f, 0.05f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.09f, 1.03f)
                arcTo(8f, 8f, 0f, false, true, 10f, 2f)
                close()
                moveToRelative(3.2f, 4.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.74f, 0.64f)
                lineToRelative(-0.01f, 0.01f)
                lineToRelative(-0.02f, 0.04f)
                lineToRelative(-0.08f, 0.14f)
                arcToRelative(194.72f, 194.72f, 0f, false, true, -2.1f, 3.64f)
                lineToRelative(-0.37f, 0.6f)
                curveToRelative(-0.1f, 0.15f, -0.2f, 0.3f, -0.3f, 0.39f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, -2.12f)
                curveToRelative(0.12f, -0.12f, 0.46f, -0.4f, 0.86f, -0.72f)
                arcToRelative(153.18f, 153.18f, 0f, false, true, 3.23f, -2.5f)
                curveToRelative(0.05f, -0.03f, 0.1f, -0.06f, 0.12f, -0.09f)
                lineToRelative(0.04f, -0.02f)
                close()
            }
        }.build()
        return _TopSpeed20!!
    }

@Suppress("ObjectPropertyName")
private var _TopSpeed20: ImageVector? = null
