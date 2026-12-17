package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TagEdit32: ImageVector
    get() {
        if (_TagEdit32 != null) {
            return _TagEdit32!!
        }
        _TagEdit32 = ImageVector.Builder(
            name = "TagEdit32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.93f, 3f)
                curveToRelative(-0.86f, 0f, -1.68f, 0.34f, -2.3f, 0.95f)
                lineTo(3.97f, 15.63f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, 4.6f)
                lineToRelative(7.81f, 7.82f)
                curveToRelative(0.37f, 0.36f, 0.8f, 0.62f, 1.25f, 0.77f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0.06f, -0.95f)
                lineToRelative(0.29f, -1.1f)
                curveToRelative(-0.07f, -0.03f, -0.13f, -0.08f, -0.18f, -0.14f)
                lineToRelative(-7.82f, -7.82f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.76f)
                lineTo(17.05f, 5.37f)
                curveToRelative(0.23f, -0.24f, 0.55f, -0.37f, 0.88f, -0.37f)
                horizontalLineToRelative(7.82f)
                curveToRelative(0.7f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(6.76f)
                curveToRelative(0.7f, 0.07f, 1.4f, 0.3f, 2f, 0.7f)
                verticalLineTo(6.24f)
                curveTo(29f, 4.45f, 27.55f, 3f, 25.75f, 3f)
                horizontalLineToRelative(-7.82f)
                close()
                moveTo(23f, 11f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(5.64f, 8.42f)
                lineToRelative(-8.6f, 8.55f)
                curveToRelative(-0.36f, 0.35f, -0.8f, 0.6f, -1.27f, 0.72f)
                lineToRelative(-3.02f, 0.78f)
                arcToRelative(1f, 1f, 0f, false, true, -1.22f, -1.22f)
                lineToRelative(0.79f, -3.05f)
                curveToRelative(0.12f, -0.46f, 0.35f, -0.88f, 0.69f, -1.21f)
                lineToRelative(8.56f, -8.64f)
                arcToRelative(2.88f, 2.88f, 0f, true, true, 4.07f, 4.07f)
                close()
            }
        }.build()
        return _TagEdit32!!
    }

@Suppress("ObjectPropertyName")
private var _TagEdit32: ImageVector? = null
