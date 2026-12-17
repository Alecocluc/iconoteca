package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Airplane16: ImageVector
    get() {
        if (_Airplane16 != null) {
            return _Airplane16!!
        }
        _Airplane16 = ImageVector.Builder(
            name = "Airplane16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.04f, 2.28f)
                curveTo(6.94f, 1.61f, 7.46f, 1f, 8.14f, 1f)
                curveToRelative(0.68f, 0f, 1.3f, 0.4f, 1.57f, 1f)
                lineToRelative(1.88f, 4.07f)
                curveToRelative(0.47f, -0.03f, 0.94f, -0.07f, 1.41f, -0.07f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                curveToRelative(-0.47f, 0f, -0.94f, -0.04f, -1.41f, -0.07f)
                lineTo(9.7f, 14f)
                curveToRelative(-0.28f, 0.6f, -0.9f, 1f, -1.56f, 1f)
                curveToRelative(-0.69f, 0f, -1.2f, -0.6f, -1.1f, -1.28f)
                lineToRelative(0.6f, -3.97f)
                lineToRelative(-1.53f, -0.08f)
                lineToRelative(-0.92f, 1.61f)
                curveToRelative(-0.25f, 0.45f, -0.73f, 0.72f, -1.24f, 0.72f)
                arcToRelative(0.96f, 0.96f, 0f, false, true, -0.96f, -0.96f)
                verticalLineTo(9.52f)
                lineToRelative(-0.51f, -0.02f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                lineTo(3f, 6.48f)
                verticalLineTo(4.96f)
                curveToRelative(0f, -0.53f, 0.43f, -0.96f, 0.96f, -0.96f)
                curveToRelative(0.51f, 0f, 0.99f, 0.27f, 1.24f, 0.72f)
                lineToRelative(0.92f, 1.6f)
                lineToRelative(1.54f, -0.07f)
                lineToRelative(-0.62f, -3.97f)
                close()
                moveTo(8.14f, 2f)
                arcToRelative(0.11f, 0.11f, 0f, false, false, -0.1f, 0.13f)
                lineTo(8.8f, 7.2f)
                lineToRelative(-3.25f, 0.16f)
                lineTo(4.33f, 5.2f)
                arcToRelative(0.43f, 0.43f, 0f, false, false, -0.33f, -0.2f)
                verticalLineToRelative(2.42f)
                lineToRelative(-1.49f, 0.07f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.01f)
                lineTo(4f, 8.57f)
                verticalLineTo(11f)
                curveToRelative(0.14f, -0.01f, 0.26f, -0.1f, 0.33f, -0.21f)
                lineToRelative(1.23f, -2.15f)
                lineToRelative(3.25f, 0.16f)
                lineToRelative(-0.78f, 5.07f)
                curveToRelative(0f, 0.07f, 0.05f, 0.13f, 0.12f, 0.13f)
                curveToRelative(0.28f, 0f, 0.54f, -0.16f, 0.65f, -0.42f)
                lineToRelative(2.16f, -4.68f)
                lineToRelative(1.94f, 0.1f)
                horizontalLineToRelative(0.1f)
                arcToRelative(1f, 1f, 0f, true, false, -0.1f, -2f)
                lineToRelative(-1.94f, 0.1f)
                lineTo(8.8f, 2.42f)
                arcTo(0.73f, 0.73f, 0f, false, false, 8.15f, 2f)
                close()
            }
        }.build()
        return _Airplane16!!
    }

@Suppress("ObjectPropertyName")
private var _Airplane16: ImageVector? = null
