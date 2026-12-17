package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TagEdit32: ImageVector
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
                moveTo(15.64f, 3.95f)
                curveToRelative(0.6f, -0.6f, 1.43f, -0.95f, 2.3f, -0.95f)
                horizontalLineToRelative(7.81f)
                curveTo(27.55f, 3f, 29f, 4.46f, 29f, 6.25f)
                verticalLineToRelative(7.45f)
                curveToRelative(-1.7f, -1.1f, -4f, -0.91f, -5.49f, 0.6f)
                lineToRelative(-8.56f, 8.63f)
                arcToRelative(4.16f, 4.16f, 0f, false, false, -1.08f, 1.89f)
                lineToRelative(-0.79f, 3.05f)
                curveToRelative(-0.08f, 0.33f, -0.1f, 0.65f, -0.06f, 0.95f)
                arcToRelative(3.24f, 3.24f, 0f, false, true, -1.25f, -0.77f)
                lineToRelative(-7.81f, -7.82f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, -4.6f)
                lineTo(15.64f, 3.95f)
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
