package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonHeart48: ImageVector
    get() {
        if (_PersonHeart48 != null) {
            return _PersonHeart48!!
        }
        _PersonHeart48 = ImageVector.Builder(
            name = "PersonHeart48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(34.8f, 27.01f)
                arcTo(6.5f, 6.5f, 0f, false, true, 44.2f, 36f)
                lineToRelative(-9.11f, 9.54f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.17f, 0f)
                lineTo(23.8f, 36f)
                arcTo(6.5f, 6.5f, 0f, false, true, 33.2f, 27f)
                lineToRelative(0.8f, 0.83f)
                lineToRelative(0.8f, -0.83f)
                close()
                moveTo(20.75f, 28f)
                curveToRelative(-0.36f, 0.8f, -0.59f, 1.64f, -0.69f, 2.5f)
                horizontalLineToRelative(-9.81f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(33f)
                curveToRelative(0f, 2.74f, 1.36f, 4.8f, 3.72f, 6.25f)
                curveToRelative(2.4f, 1.46f, 5.85f, 2.25f, 9.78f, 2.25f)
                curveToRelative(1.4f, 0f, 2.75f, -0.1f, 4f, -0.3f)
                lineToRelative(2.06f, 2.15f)
                curveToRelative(-1.89f, 0.44f, -3.94f, 0.65f, -6.06f, 0.65f)
                curveToRelative(-4.21f, 0f, -8.15f, -0.84f, -11.08f, -2.62f)
                curveTo(7.94f, 39.57f, 6f, 36.76f, 6f, 33f)
                verticalLineToRelative(-0.75f)
                curveTo(6f, 29.9f, 7.9f, 28f, 10.25f, 28f)
                horizontalLineToRelative(10.5f)
                close()
                moveTo(22f, 4f)
                arcToRelative(10f, 10f, 0f, true, true, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, -20f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 0f, 15f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 0f, -15f)
                close()
            }
        }.build()
        return _PersonHeart48!!
    }

@Suppress("ObjectPropertyName")
private var _PersonHeart48: ImageVector? = null
