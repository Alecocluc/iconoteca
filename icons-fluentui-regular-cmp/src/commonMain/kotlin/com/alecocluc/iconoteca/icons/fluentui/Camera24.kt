package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Camera24: ImageVector
    get() {
        if (_Camera24 != null) {
            return _Camera24!!
        }
        _Camera24 = ImageVector.Builder(
            name = "Camera24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.92f, 2.5f)
                curveToRelative(0.8f, 0f, 1.54f, 0.43f, 1.94f, 1.11f)
                lineToRelative(0.82f, 1.4f)
                horizontalLineToRelative(2.07f)
                curveTo(20.55f, 5f, 22f, 6.45f, 22f, 8.24f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 17.75f)
                verticalLineToRelative(-9.5f)
                curveTo(2f, 6.45f, 3.46f, 5f, 5.25f, 5f)
                horizontalLineToRelative(2.08f)
                lineToRelative(0.88f, -1.42f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 1.91f, -1.08f)
                horizontalLineToRelative(3.8f)
                close()
                moveToRelative(0f, 1.5f)
                horizontalLineToRelative(-3.8f)
                curveToRelative(-0.22f, 0f, -0.43f, 0.1f, -0.57f, 0.27f)
                lineToRelative(-0.07f, 0.1f)
                lineToRelative(-1.1f, 1.77f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.63f, 0.36f)
                horizontalLineToRelative(-2.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(13.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-9.5f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.65f, -0.37f)
                lineToRelative(-1.03f, -1.76f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.65f, -0.37f)
                close()
                moveTo(12f, 8f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
            }
        }.build()
        return _Camera24!!
    }

@Suppress("ObjectPropertyName")
private var _Camera24: ImageVector? = null
