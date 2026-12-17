package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PeopleStar48: ImageVector
    get() {
        if (_PeopleStar48 != null) {
            return _PeopleStar48!!
        }
        _PeopleStar48 = ImageVector.Builder(
            name = "PeopleStar48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 14f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -11f, 0f)
                close()
                moveTo(16f, 6f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(14.5f, 10f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -7f, 0f)
                close()
                moveToRelative(3.5f, -6f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, 12f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(6.75f, 25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 3f, 28.75f)
                verticalLineToRelative(1.3f)
                arcToRelative(3.76f, 3.76f, 0f, false, false, 0.03f, 0.42f)
                arcToRelative(8.69f, 8.69f, 0f, false, false, 1.7f, 4.16f)
                curveTo(6.47f, 36.95f, 9.82f, 39f, 16f, 39f)
                curveToRelative(2.59f, 0f, 4.68f, -0.36f, 6.36f, -0.95f)
                curveToRelative(-0.2f, -0.82f, -0.32f, -1.67f, -0.35f, -2.54f)
                curveToRelative(-1.45f, 0.59f, -3.4f, 0.99f, -6.01f, 0.99f)
                curveToRelative(-5.57f, 0f, -8.1f, -1.82f, -9.29f, -3.38f)
                arcToRelative(6.19f, 6.19f, 0f, false, true, -1.21f, -3.13f)
                verticalLineToRelative(-1.24f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(17.63f)
                curveToRelative(0.6f, -0.85f, 1.3f, -1.62f, 2.08f, -2.3f)
                curveToRelative(-0.38f, -0.13f, -0.79f, -0.2f, -1.21f, -0.2f)
                horizontalLineTo(6.75f)
                close()
                moveTo(46f, 35f)
                arcToRelative(11f, 11f, 0f, true, true, -22f, 0f)
                arcToRelative(11f, 11f, 0f, false, true, 22f, 0f)
                close()
                moveToRelative(-9.81f, -6.6f)
                curveToRelative(-0.37f, -1.2f, -2f, -1.2f, -2.38f, 0f)
                lineToRelative(-1.2f, 3.83f)
                horizontalLineToRelative(-3.86f)
                curveToRelative(-1.2f, 0f, -1.71f, 1.62f, -0.73f, 2.36f)
                lineToRelative(3.12f, 2.37f)
                lineToRelative(-1.2f, 3.83f)
                curveToRelative(-0.37f, 1.2f, 0.95f, 2.2f, 1.94f, 1.45f)
                lineTo(35f, 39.88f)
                lineToRelative(3.12f, 2.36f)
                curveToRelative(0.99f, 0.75f, 2.3f, -0.25f, 1.93f, -1.45f)
                lineToRelative(-1.2f, -3.83f)
                lineToRelative(3.13f, -2.37f)
                curveToRelative(0.98f, -0.74f, 0.48f, -2.36f, -0.73f, -2.36f)
                horizontalLineToRelative(-3.87f)
                lineTo(36.2f, 28.4f)
                close()
            }
        }.build()
        return _PeopleStar48!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleStar48: ImageVector? = null
