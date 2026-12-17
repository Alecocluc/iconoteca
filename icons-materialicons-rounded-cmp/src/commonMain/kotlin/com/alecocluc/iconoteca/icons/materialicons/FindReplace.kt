package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.FindReplace: ImageVector
    get() {
        if (_FindReplace != null) {
            return _FindReplace!!
        }
        _FindReplace = ImageVector.Builder(
            name = "FindReplace",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 6f)
                curveToRelative(1.38f, 0f, 2.63f, 0.56f, 3.54f, 1.46f)
                lineToRelative(-1.69f, 1.69f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.36f, 0.85f)
                horizontalLineToRelative(4.29f)
                curveToRelative(0.28f, 0f, 0.5f, -0.22f, 0.5f, -0.5f)
                verticalLineTo(5.21f)
                curveToRelative(0f, -0.45f, -0.54f, -0.67f, -0.85f, -0.35f)
                lineToRelative(-1.2f, 1.2f)
                arcTo(6.943f, 6.943f, 0f, false, false, 11f, 4f)
                curveTo(7.96f, 4f, 5.38f, 5.94f, 4.42f, 8.64f)
                curveToRelative(-0.24f, 0.66f, 0.23f, 1.36f, 0.93f, 1.36f)
                curveToRelative(0.42f, 0f, 0.79f, -0.26f, 0.93f, -0.66f)
                arcTo(5.007f, 5.007f, 0f, false, true, 11f, 6f)
                close()
                moveToRelative(5.64f, 9.14f)
                curveToRelative(0.4f, -0.54f, 0.72f, -1.15f, 0.95f, -1.8f)
                curveToRelative(0.23f, -0.65f, -0.25f, -1.34f, -0.94f, -1.34f)
                arcToRelative(0.98f, 0.98f, 0f, false, false, -0.93f, 0.66f)
                arcTo(5.007f, 5.007f, 0f, false, true, 11f, 16f)
                curveToRelative(-1.38f, 0f, -2.63f, -0.56f, -3.54f, -1.46f)
                lineToRelative(1.69f, -1.69f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.36f, -0.85f)
                horizontalLineTo(4.5f)
                curveToRelative(-0.28f, 0f, -0.5f, 0.22f, -0.5f, 0.5f)
                verticalLineToRelative(4.29f)
                curveToRelative(0f, 0.45f, 0.54f, 0.67f, 0.85f, 0.35f)
                lineToRelative(1.2f, -1.2f)
                arcToRelative(6.984f, 6.984f, 0f, false, false, 9.09f, 0.7f)
                lineToRelative(4.11f, 4.11f)
                curveToRelative(0.41f, 0.41f, 1.08f, 0.41f, 1.49f, 0f)
                curveToRelative(0.41f, -0.41f, 0.41f, -1.08f, 0f, -1.49f)
                lineToRelative(-4.1f, -4.12f)
                close()
            }
        }.build()
        return _FindReplace!!
    }

@Suppress("ObjectPropertyName")
private var _FindReplace: ImageVector? = null
