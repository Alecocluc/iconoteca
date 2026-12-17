package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Chess20: ImageVector
    get() {
        if (_Chess20 != null) {
            return _Chess20!!
        }
        _Chess20 = ImageVector.Builder(
            name = "Chess20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2.6f)
                arcToRelative(3f, 3f, 0f, false, false, 2.2f, 2.89f)
                arcToRelative(16.03f, 16.03f, 0f, false, true, -1.67f, 6.05f)
                curveToRelative(0.18f, 0.21f, 0.36f, 0.37f, 0.5f, 0.49f)
                curveToRelative(0.51f, 0.43f, 0.97f, 1.14f, 0.97f, 2.02f)
                curveToRelative(0f, 0.54f, -0.18f, 1.04f, -0.48f, 1.45f)
                horizontalLineTo(17f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-0.3f)
                curveToRelative(0f, -0.35f, -0.12f, -0.68f, -0.3f, -0.94f)
                arcTo(15.03f, 15.03f, 0f, false, true, 15.8f, 8f)
                arcTo(3f, 3f, 0f, false, false, 18f, 5.1f)
                verticalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(0.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(0.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-0.75f)
                close()
                moveToRelative(-4f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -2.24f, 5f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(0.52f)
                arcToRelative(5.76f, 5.76f, 0f, false, true, -1.9f, 3.3f)
                curveToRelative(-0.35f, 0.28f, -0.62f, 0.73f, -0.62f, 1.25f)
                curveToRelative(0f, 0.8f, 0.65f, 1.45f, 1.45f, 1.45f)
                horizontalLineToRelative(6.1f)
                curveToRelative(0.8f, 0f, 1.45f, -0.65f, 1.45f, -1.45f)
                curveToRelative(0f, -0.52f, -0.27f, -0.97f, -0.62f, -1.26f)
                arcTo(5.76f, 5.76f, 0f, false, true, 8.48f, 12f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-0.26f)
                arcTo(3f, 3f, 0f, false, false, 6.5f, 5f)
                close()
            }
        }.build()
        return _Chess20!!
    }

@Suppress("ObjectPropertyName")
private var _Chess20: ImageVector? = null
