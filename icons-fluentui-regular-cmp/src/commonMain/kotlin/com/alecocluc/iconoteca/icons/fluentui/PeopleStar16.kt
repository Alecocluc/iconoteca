package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PeopleStar16: ImageVector
    get() {
        if (_PeopleStar16 != null) {
            return _PeopleStar16!!
        }
        _PeopleStar16 = ImageVector.Builder(
            name = "PeopleStar16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 7f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveToRelative(0.48f, 1.86f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.96f, 0f)
                lineToRelative(-0.47f, 1.53f)
                horizontalLineTo(9f)
                curveToRelative(-0.48f, 0f, -0.68f, 0.65f, -0.3f, 0.95f)
                lineToRelative(1.26f, 0.94f)
                lineToRelative(-0.48f, 1.53f)
                curveToRelative(-0.15f, 0.49f, 0.38f, 0.89f, 0.77f, 0.59f)
                lineToRelative(1.25f, -0.95f)
                lineToRelative(1.25f, 0.95f)
                curveToRelative(0.4f, 0.3f, 0.92f, -0.1f, 0.77f, -0.59f)
                lineToRelative(-0.48f, -1.53f)
                lineToRelative(1.25f, -0.94f)
                curveToRelative(0.4f, -0.3f, 0.2f, -0.95f, -0.3f, -0.95f)
                horizontalLineToRelative(-1.54f)
                lineToRelative(-0.47f, -1.53f)
                close()
                moveTo(7.26f, 8f)
                curveToRelative(-0.26f, 0.3f, -0.48f, 0.64f, -0.66f, 1f)
                horizontalLineTo(2.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                curveToRelative(0f, 0.5f, 0.3f, 1f, 0.93f, 1.38f)
                curveToRelative(0.63f, 0.38f, 1.54f, 0.62f, 2.57f, 0.62f)
                curveToRelative(0.36f, 0f, 0.7f, -0.03f, 1.02f, -0.09f)
                curveToRelative(0.02f, 0.34f, 0.08f, 0.67f, 0.16f, 1f)
                curveToRelative(-0.38f, 0.06f, -0.77f, 0.09f, -1.18f, 0.09f)
                arcToRelative(6.02f, 6.02f, 0f, false, true, -3.09f, -0.77f)
                curveTo(1.1f, 11.73f, 0.5f, 10.97f, 0.5f, 10f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(4.76f)
                close()
                moveTo(5f, 1.5f)
                arcTo(2.75f, 2.75f, 0f, true, true, 5f, 7f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 0f, -5.5f)
                close()
                moveToRelative(6.73f, 1f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 2.02f, 2.25f)
                verticalLineToRelative(0.23f)
                curveToRelative(-0.06f, 0.49f, -0.27f, 0.93f, -0.58f, 1.28f)
                arcTo(5.5f, 5.5f, 0f, false, false, 11.51f, 6f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -0.02f, 0f)
                curveToRelative(-0.58f, 0f, -1.14f, 0.1f, -1.66f, 0.26f)
                arcToRelative(2.24f, 2.24f, 0f, false, true, -0.57f, -1.28f)
                lineToRelative(-0.01f, -0.23f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(0.23f)
                close()
                moveTo(5f, 2.5f)
                arcTo(1.75f, 1.75f, 0f, true, false, 5f, 6f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, -3.5f)
                close()
            }
        }.build()
        return _PeopleStar16!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleStar16: ImageVector? = null
