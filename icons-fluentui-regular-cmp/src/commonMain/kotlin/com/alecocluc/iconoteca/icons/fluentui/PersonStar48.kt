package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonStar48: ImageVector
    get() {
        if (_PersonStar48 != null) {
            return _PersonStar48!!
        }
        _PersonStar48 = ImageVector.Builder(
            name = "PersonStar48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 4f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, -20f)
                close()
                moveToRelative(-7.5f, 10f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 15f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, -15f, 0f)
                close()
                moveToRelative(-4.25f, 14f)
                arcTo(4.25f, 4.25f, 0f, false, false, 8f, 32.25f)
                verticalLineTo(33f)
                curveToRelative(0f, 3.76f, 1.94f, 6.57f, 4.92f, 8.38f)
                curveTo(15.85f, 43.16f, 19.79f, 44f, 24f, 44f)
                curveToRelative(0.53f, 0f, 1.06f, -0.01f, 1.58f, -0.04f)
                curveToRelative(-0.7f, -0.74f, -1.33f, -1.57f, -1.84f, -2.46f)
                curveToRelative(-3.82f, -0.04f, -7.16f, -0.82f, -9.52f, -2.26f)
                curveToRelative(-2.36f, -1.43f, -3.72f, -3.5f, -3.72f, -6.24f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineTo(22.8f)
                curveToRelative(0.33f, -0.88f, 0.74f, -1.72f, 1.24f, -2.5f)
                horizontalLineTo(12.25f)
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
        return _PersonStar48!!
    }

@Suppress("ObjectPropertyName")
private var _PersonStar48: ImageVector? = null
