package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Balloon16: ImageVector
    get() {
        if (_Balloon16 != null) {
            return _Balloon16!!
        }
        _Balloon16 = ImageVector.Builder(
            name = "Balloon16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                curveToRelative(0.66f, 0f, 1.28f, 0.33f, 1.73f, 0.77f)
                curveToRelative(0.44f, 0.45f, 0.77f, 1.07f, 0.77f, 1.73f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                curveToRelative(0f, -0.34f, -0.17f, -0.72f, -0.48f, -1.02f)
                curveTo(8.72f, 4.18f, 8.34f, 4f, 8f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(1f, 7.46f)
                arcToRelative(4.49f, 4.49f, 0f, false, false, 2.64f, -1.72f)
                arcTo(6.15f, 6.15f, 0f, false, false, 12.5f, 5.5f)
                curveTo(12.5f, 3.27f, 10.82f, 1f, 8f, 1f)
                arcToRelative(4.44f, 4.44f, 0f, false, false, -4.5f, 4.5f)
                curveToRelative(0f, 1.37f, 0.55f, 2.73f, 1.36f, 3.74f)
                curveToRelative(0.7f, 0.87f, 1.62f, 1.55f, 2.64f, 1.72f)
                verticalLineTo(11f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineTo(11f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(9.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-0.04f)
                close()
                moveTo(8f, 2f)
                curveToRelative(2.18f, 0f, 3.5f, 1.73f, 3.5f, 3.5f)
                curveToRelative(0f, 1.12f, -0.45f, 2.26f, -1.14f, 3.12f)
                curveTo(9.66f, 9.49f, 8.79f, 10f, 8f, 10f)
                curveToRelative(-0.8f, 0f, -1.66f, -0.5f, -2.36f, -1.38f)
                curveToRelative(-0.69f, -0.86f, -1.14f, -2f, -1.14f, -3.12f)
                curveTo(4.5f, 3.73f, 5.82f, 2f, 8f, 2f)
                close()
            }
        }.build()
        return _Balloon16!!
    }

@Suppress("ObjectPropertyName")
private var _Balloon16: ImageVector? = null
