package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TagDismiss24: ImageVector
    get() {
        if (_TagDismiss24 != null) {
            return _TagDismiss24!!
        }
        _TagDismiss24 = ImageVector.Builder(
            name = "TagDismiss24",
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
                curveToRelative(0f, 0.86f, -0.34f, 1.69f, -0.95f, 2.3f)
                lineToRelative(-0.03f, 0.03f)
                arcToRelative(6.47f, 6.47f, 0f, false, false, -1.43f, -0.7f)
                lineToRelative(0.4f, -0.4f)
                curveToRelative(0.33f, -0.32f, 0.51f, -0.76f, 0.51f, -1.23f)
                verticalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-5.47f)
                curveToRelative(-0.46f, 0f, -0.9f, 0.18f, -1.23f, 0.51f)
                lineToRelative(-8.52f, 8.53f)
                curveToRelative(-0.67f, 0.68f, -0.66f, 1.78f, 0.02f, 2.46f)
                lineTo(9f, 19.45f)
                curveToRelative(0.64f, 0.64f, 1.64f, 0.68f, 2.33f, 0.13f)
                curveToRelative(0.17f, 0.49f, 0.39f, 0.95f, 0.65f, 1.38f)
                curveToRelative(-1.25f, 0.8f, -2.94f, 0.65f, -4.04f, -0.45f)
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
                moveToRelative(0.5f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, -11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, 11f)
                close()
                moveToRelative(-2.35f, -7.85f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(1.65f, 1.64f)
                lineToRelative(1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineToRelative(-1.64f, 1.65f)
                lineToRelative(1.64f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-1.65f, -1.64f)
                lineToRelative(-1.65f, 1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(1.64f, -1.65f)
                lineToRelative(-1.64f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
            }
        }.build()
        return _TagDismiss24!!
    }

@Suppress("ObjectPropertyName")
private var _TagDismiss24: ImageVector? = null
