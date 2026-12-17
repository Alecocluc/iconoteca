package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PeopleStar20: ImageVector
    get() {
        if (_PeopleStar20 != null) {
            return _PeopleStar20!!
        }
        _PeopleStar20 = ImageVector.Builder(
            name = "PeopleStar20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 5.75f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, 4.5f, 0f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -4.5f, 0f)
                close()
                moveTo(6.75f, 2.5f)
                arcToRelative(3.25f, 3.25f, 0f, true, false, 0f, 6.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, -6.5f)
                close()
                moveTo(1.5f, 12f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineTo(10f)
                arcToRelative(2f, 2f, 0f, false, true, 1f, 0.26f)
                curveToRelative(-0.28f, 0.23f, -0.54f, 0.49f, -0.77f, 0.77f)
                arcTo(1f, 1f, 0f, false, false, 10f, 11f)
                horizontalLineTo(3.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(0.16f)
                lineToRelative(0.06f, 0.33f)
                curveToRelative(0.07f, 0.27f, 0.2f, 0.64f, 0.45f, 1f)
                curveTo(3.49f, 14.2f, 4.5f, 15f, 6.75f, 15f)
                curveToRelative(0.95f, 0f, 1.69f, -0.15f, 2.25f, -0.37f)
                curveToRelative(0.01f, 0.35f, 0.05f, 0.7f, 0.12f, 1.02f)
                curveToRelative(-0.64f, 0.22f, -1.42f, 0.35f, -2.37f, 0.35f)
                curveToRelative(-2.51f, 0f, -3.87f, -0.92f, -4.57f, -1.93f)
                arcToRelative(3.95f, 3.95f, 0f, false, true, -0.68f, -1.99f)
                verticalLineTo(12f)
                close()
                moveTo(13f, 6.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
                moveTo(14.5f, 4f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
                moveTo(19f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4.02f, -2.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.96f, 0f)
                lineToRelative(-0.47f, 1.53f)
                horizontalLineTo(12f)
                curveToRelative(-0.48f, 0f, -0.69f, 0.65f, -0.3f, 0.95f)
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
            }
        }.build()
        return _PeopleStar20!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleStar20: ImageVector? = null
