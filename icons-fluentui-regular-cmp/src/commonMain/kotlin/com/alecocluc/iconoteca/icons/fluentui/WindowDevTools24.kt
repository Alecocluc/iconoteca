package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WindowDevTools24: ImageVector
    get() {
        if (_WindowDevTools24 != null) {
            return _WindowDevTools24!!
        }
        _WindowDevTools24 = ImageVector.Builder(
            name = "WindowDevTools24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(5.66f)
                arcToRelative(1.4f, 1.4f, 0f, false, false, -0.99f, -0.8f)
                arcToRelative(5.08f, 5.08f, 0f, false, false, -0.51f, -0.08f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(-15f)
                verticalLineToRelative(9.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(5.68f)
                lineToRelative(-0.19f, 0.19f)
                curveToRelative(-0.37f, 0.37f, -0.6f, 0.83f, -0.7f, 1.31f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                close()
                moveToRelative(13f, 5.68f)
                lineToRelative(-1.72f, -1.71f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(1.7f, 1.7f)
                arcToRelative(5.12f, 5.12f, 0f, false, true, 1.07f, -1.05f)
                close()
                moveTo(4.5f, 7f)
                horizontalLineToRelative(15f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(7f)
                close()
                moveToRelative(6.28f, 4.28f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-3f, 3f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(3f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-2.47f, -2.47f)
                lineToRelative(2.47f, -2.47f)
                close()
                moveToRelative(9.02f, 0.81f)
                curveToRelative(0.35f, 0.08f, 0.44f, 0.51f, 0.18f, 0.77f)
                lineToRelative(-1.9f, 1.9f)
                arcToRelative(1.53f, 1.53f, 0f, false, false, 2.16f, 2.16f)
                lineToRelative(1.9f, -1.9f)
                curveToRelative(0.26f, -0.26f, 0.69f, -0.17f, 0.77f, 0.18f)
                arcToRelative(4.07f, 4.07f, 0f, false, true, -5.57f, 4.62f)
                lineToRelative(-2.73f, 2.73f)
                arcToRelative(1.53f, 1.53f, 0f, false, true, -2.16f, -2.16f)
                lineToRelative(2.73f, -2.73f)
                arcToRelative(4.07f, 4.07f, 0f, false, true, 4.62f, -5.57f)
                close()
            }
        }.build()
        return _WindowDevTools24!!
    }

@Suppress("ObjectPropertyName")
private var _WindowDevTools24: ImageVector? = null
