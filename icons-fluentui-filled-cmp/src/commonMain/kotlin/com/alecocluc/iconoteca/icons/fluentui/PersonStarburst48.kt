package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonStarburst48: ImageVector
    get() {
        if (_PersonStarburst48 != null) {
            return _PersonStarburst48!!
        }
        _PersonStarburst48 = ImageVector.Builder(
            name = "PersonStarburst48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.1f, 7.28f)
                arcToRelative(5.25f, 5.25f, 0f, false, true, 6.95f, -2.85f)
                lineTo(23f, 5.71f)
                curveToRelative(0.69f, 0.3f, 1.47f, 0.3f, 2.16f, 0.01f)
                lineToRelative(2.96f, -1.25f)
                arcToRelative(5.25f, 5.25f, 0f, false, true, 6.92f, 2.9f)
                lineToRelative(1.18f, 2.99f)
                curveToRelative(0.28f, 0.7f, 0.83f, 1.25f, 1.53f, 1.53f)
                lineToRelative(2.97f, 1.21f)
                arcToRelative(5.25f, 5.25f, 0f, false, true, 2.85f, 6.95f)
                lineTo(42.29f, 23f)
                curveToRelative(-0.3f, 0.69f, -0.3f, 1.47f, -0.01f, 2.16f)
                lineToRelative(1.25f, 2.96f)
                arcToRelative(5.25f, 5.25f, 0f, false, true, -2.9f, 6.92f)
                lineToRelative(-2.99f, 1.18f)
                curveToRelative(-0.7f, 0.28f, -1.25f, 0.83f, -1.53f, 1.53f)
                lineToRelative(-1.21f, 2.97f)
                arcToRelative(5.25f, 5.25f, 0f, false, true, -6.95f, 2.85f)
                lineTo(25f, 42.29f)
                curveToRelative(-0.69f, -0.3f, -1.47f, -0.3f, -2.16f, -0.01f)
                lineToRelative(-2.96f, 1.25f)
                arcToRelative(5.25f, 5.25f, 0f, false, true, -6.92f, -2.9f)
                lineToRelative(-1.18f, -2.99f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -1.53f, -1.53f)
                lineTo(7.28f, 34.9f)
                arcToRelative(5.25f, 5.25f, 0f, false, true, -2.85f, -6.95f)
                lineTo(5.71f, 25f)
                curveToRelative(0.3f, -0.69f, 0.3f, -1.47f, 0.01f, -2.16f)
                lineToRelative(-1.25f, -2.96f)
                arcToRelative(5.25f, 5.25f, 0f, false, true, 2.9f, -6.92f)
                lineToRelative(2.99f, -1.18f)
                curveToRelative(0.7f, -0.28f, 1.25f, -0.83f, 1.53f, -1.53f)
                lineToRelative(1.21f, -2.97f)
                close()
                moveTo(30.03f, 24f)
                horizontalLineTo(17f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 2.49f, 1.48f, 5.02f, 4.15f, 6.55f)
                arcTo(11.19f, 11.19f, 0f, false, false, 24f, 36.07f)
                curveToRelative(2.14f, 0f, 4.18f, -0.5f, 5.84f, -1.51f)
                curveTo(32.52f, 33.03f, 34f, 30.49f, 34f, 28f)
                verticalLineToRelative(-1f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(30.03f)
                close()
                moveTo(24f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, -11f)
                close()
            }
        }.build()
        return _PersonStarburst48!!
    }

@Suppress("ObjectPropertyName")
private var _PersonStarburst48: ImageVector? = null
