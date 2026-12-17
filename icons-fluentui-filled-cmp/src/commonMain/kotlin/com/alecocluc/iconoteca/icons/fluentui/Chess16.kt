package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Chess16: ImageVector
    get() {
        if (_Chess16 != null) {
            return _Chess16!!
        }
        _Chess16 = ImageVector.Builder(
            name = "Chess16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 4f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                horizontalLineToRelative(-0.46f)
                arcToRelative(3.44f, 3.44f, 0f, false, false, 1.69f, 2.3f)
                curveToRelative(0.42f, 0.26f, 0.77f, 0.73f, 0.77f, 1.3f)
                curveToRelative(0f, 0.78f, -0.62f, 1.4f, -1.4f, 1.4f)
                horizontalLineTo(2.4f)
                arcTo(1.4f, 1.4f, 0f, false, true, 1f, 13.6f)
                curveToRelative(0f, -0.57f, 0.35f, -1.04f, 0.77f, -1.3f)
                curveToRelative(0.6f, -0.38f, 1.49f, -1.11f, 1.69f, -2.3f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2f, -4f)
                close()
                moveToRelative(4f, -3f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(1f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(0.25f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                curveToRelative(0.07f, 4.14f, 1f, 5.75f, 1.46f, 6.3f)
                curveToRelative(0.25f, 0.3f, 0.54f, 0.74f, 0.54f, 1.27f)
                curveToRelative(0f, 0.8f, -0.64f, 1.43f, -1.43f, 1.43f)
                horizontalLineTo(9.53f)
                curveToRelative(0.3f, -0.4f, 0.47f, -0.9f, 0.47f, -1.43f)
                curveToRelative(0f, -0.9f, -0.48f, -1.6f, -1f, -2.02f)
                curveToRelative(0.45f, -0.9f, 0.94f, -2.57f, 1f, -5.55f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(1.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineTo(9f)
                close()
            }
        }.build()
        return _Chess16!!
    }

@Suppress("ObjectPropertyName")
private var _Chess16: ImageVector? = null
