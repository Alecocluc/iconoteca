package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TagEdit24: ImageVector
    get() {
        if (_TagEdit24 != null) {
            return _TagEdit24!!
        }
        _TagEdit24 = ImageVector.Builder(
            name = "TagEdit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.75f, 2f)
                curveTo(20.99f, 2f, 22f, 3f, 22f, 4.25f)
                verticalLineToRelative(5.46f)
                curveToRelative(0f, 0.36f, -0.06f, 0.72f, -0.18f, 1.05f)
                curveToRelative(-0.4f, -0.34f, -0.87f, -0.56f, -1.36f, -0.68f)
                curveToRelative(0.03f, -0.12f, 0.04f, -0.24f, 0.04f, -0.37f)
                verticalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-5.47f)
                curveToRelative(-0.46f, 0f, -0.9f, 0.18f, -1.23f, 0.51f)
                lineToRelative(-8.52f, 8.53f)
                curveToRelative(-0.67f, 0.68f, -0.66f, 1.78f, 0.02f, 2.46f)
                lineTo(9f, 19.45f)
                curveToRelative(0.32f, 0.32f, 0.74f, 0.5f, 1.17f, 0.51f)
                lineToRelative(-0.12f, 0.45f)
                curveToRelative(-0.09f, 0.36f, -0.08f, 0.72f, 0.01f, 1.05f)
                arcToRelative(3.24f, 3.24f, 0f, false, true, -2.12f, -0.95f)
                lineTo(3.5f, 16.06f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, -4.6f)
                lineToRelative(8.5f, -8.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 2.3f, -0.96f)
                horizontalLineToRelative(5.46f)
                close()
                moveTo(17f, 5.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
                moveToRelative(1.1f, 6.17f)
                lineToRelative(-5.9f, 5.9f)
                curveToRelative(-0.35f, 0.35f, -0.6f, 0.78f, -0.7f, 1.25f)
                lineToRelative(-0.47f, 1.83f)
                curveToRelative(-0.2f, 0.8f, 0.53f, 1.52f, 1.32f, 1.32f)
                lineToRelative(1.83f, -0.46f)
                curveToRelative(0.47f, -0.12f, 0.9f, -0.36f, 1.25f, -0.7f)
                lineToRelative(5.9f, -5.9f)
                arcToRelative(2.29f, 2.29f, 0f, false, false, -3.23f, -3.24f)
                close()
            }
        }.build()
        return _TagEdit24!!
    }

@Suppress("ObjectPropertyName")
private var _TagEdit24: ImageVector? = null
