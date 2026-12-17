package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Camera28: ImageVector
    get() {
        if (_Camera28 != null) {
            return _Camera28!!
        }
        _Camera28 = ImageVector.Builder(
            name = "Camera28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.95f, 2.5f)
                curveToRelative(0.78f, 0f, 1.5f, 0.4f, 1.91f, 1.06f)
                lineTo(20.38f, 6f)
                horizontalLineToRelative(2.37f)
                curveTo(24.55f, 6f, 26f, 7.46f, 26f, 9.25f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 21.75f)
                verticalLineTo(9.25f)
                curveTo(2f, 7.45f, 3.46f, 6f, 5.25f, 6f)
                horizontalLineToRelative(2.57f)
                lineTo(9.2f, 3.62f)
                curveToRelative(0.4f, -0.69f, 1.14f, -1.12f, 1.95f, -1.12f)
                horizontalLineToRelative(5.8f)
                close()
                moveToRelative(0f, 1.5f)
                horizontalLineToRelative(-5.8f)
                curveToRelative(-0.23f, 0f, -0.45f, 0.1f, -0.59f, 0.28f)
                lineToRelative(-0.06f, 0.1f)
                lineToRelative(-1.6f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.65f, 0.37f)
                horizontalLineToRelative(-3f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(17.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(9.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-2.79f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.63f, -0.35f)
                lineToRelative(-1.74f, -2.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.64f, -0.35f)
                close()
                moveTo(14f, 9.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
            }
        }.build()
        return _Camera28!!
    }

@Suppress("ObjectPropertyName")
private var _Camera28: ImageVector? = null
